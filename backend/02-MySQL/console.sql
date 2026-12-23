insert into account(name,money) values('aaa',1000),('bbb',2000),('ccc',3000);
show create table account;
select * from account;

#查看索引
show index from account;

#创建索引
create index idx_account_name on account(name);
create index idx_account_name_id on account(name,id);

# 删除
drop index idx_account_name on account;

show global status like 'Com_______';

update account set money =0 where name = 'aaa';

show variables like 'slow_query_log';

explain select @@have_profiling;
select @@profiling;
# 设置为1
set profiling = 1;

show profiles;

select substring('hello',1,2);

# 视图
create or replace view v_account as select id,name,money from account where money > 1000;
alter view v_account as select id,name from account;
select * from v_account;

drop view if exists v_account;

insert into v_account values(6,'ddd',0);
insert into v_account values(7,'eee',2000);


# 存储过程
create procedure sp_account(in money int,out msg varchar(20))
begin
    if money > 1000 then
        set msg = 'money > 1000';
    elseif money < 1000 then
        set msg ='money < 1000';
    else
        set msg= 'money = 1000';
    end if;
end;

# 调用存储过程
call sp_account(50,@msg);
select @msg;

select * from information_schema.ROUTINES where ROUTINE_SCHEMA = 'my';
show create procedure sp_account;

drop procedure p1;

create procedure p1(in n int)
begin
    declare sum int default 0;
    while n > 0 do
        set sum = sum + n;
        set n = n - 1;
    end while;
    select sum;
end;

create procedure p2(in n int)
begin
    declare sum int default 0;
    repeat
        set sum = sum + n;
        set n = n - 1;
    until n = 0
    end repeat;
    select sum;
end;

create procedure p3(in n int)
begin
    declare sum int default 0;
    sum:loop
        if n <= 0 then
            leave sum;
        end if;
        set sum = sum + n;
        set n = n - 1;
    end loop sum;
    select sum;
end;

call p1(100);
call p2(100);
call p3(100);

select count(*) into @count from account;
select @count;

create procedure p4()
begin
    declare done int default 0;
    declare name varchar(10);
    declare u_cursor cursor for select name from account;
    declare continue handler for not found set done = 1;

    create table if not exists account_copy(
        id int primary key auto_increment,
        name varchar(10)
    );

    open u_cursor;

    read_loop: loop
        fetch u_cursor into name;
        if done then
            leave read_loop;
        end if;
        insert into account_copy(name) values(name);
    end loop;

    close u_cursor;
end;

call p4();

DELIMITER $$

CREATE PROCEDURE TransferIdNameData()
BEGIN
    DECLARE done INT DEFAULT FALSE;
    DECLARE v_id INT;
    DECLARE v_name VARCHAR(255);

    -- 声明游标
    DECLARE cur CURSOR FOR SELECT id, name FROM account;

    -- 声明异常处理
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;

    -- 创建目标表
    CREATE TABLE IF NOT EXISTS account_copy (
        id INT PRIMARY KEY,
        name VARCHAR(255)
    );

    -- 开始事务
    START TRANSACTION;

    -- 打开游标
    OPEN cur;

    -- 循环读取数据
    read_loop: LOOP
        FETCH cur INTO v_id, v_name;

        IF done THEN
            LEAVE read_loop;
        END IF;

        -- 插入数据到目标表
        INSERT INTO account_copy (id, name) VALUES (v_id, v_name)
        ON DUPLICATE KEY UPDATE name = v_name;
    END LOOP;

    -- 关闭游标
    CLOSE cur;

    -- 提交事务
    COMMIT;

END$$

DELIMITER ;

call TransferIdNameData();

# 存储函数
create function p5(n int)
    returns int deterministic -- 函数的返回值类型
begin
    declare sum int default 0;
    while n>0 do
        set sum:=sum+n;
        set n:=n-1;
    end while;
    return sum;
end;

select p5(100);


# 触发器
set @msg='';
create trigger t1
after insert on account for each row
begin
    set @msg:=concat(now(),'添加了一个数据:',new.id,' ',new.name,' ',new.money);
end;

insert into account(name,money) values('xiha',1000);

select @msg;

show triggers;
drop trigger t1;

# 错误日志
show variables like 'log_error';
# 二进制日志
show variables like 'binlog_format';

# 二进制日志过期时间
show variables like '%binlog_expire_logs_seconds%';

show variables like '%general_log%';

show variables like '%long_query_time%';

insert into account(id,name,money) values(1,'xiaoha',1000),(2,'daha',1000);