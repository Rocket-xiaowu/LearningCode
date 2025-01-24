// 1.alloc
// let buf = Buffer.alloc(10);
// console.log(buf);
// 2.allocunsafe
// 该方式的内存会复用，申请的内存中可能存有其他程序的数据，所以不安全
// let buf_2 = Buffer.allocUnsafe(10);
// console.log(buf_2);
// 3.from
// let buf_3 = Buffer.from('hello');//以16进制来储存
// console.log(buf_3);


// 前两种方式会初始化为0
// buffer与字符串的转换
// let buf_4 = Buffer.from([105, 108, 111, 118, 101, 121, 111, 117]);
// console.log(buf_4.toString());//UTF-8的编码方式转换
// 可以通过数据下标方式访问和修改
// buf_3[0] = 95;
// console.log(buf_3);


// 注意
// 溢出
// 因为buffer申请的空间一个单位是一个字节，一个字节储存八个二进制数，八个二进制数最大为255
// 当存储数据超出是，会舍弃高位的数字
// let buf = Buffer.from('hello');
// console.log(buf);
// buf[0] = 361;//361对应的二进制是 0001 0110 1001，舍弃高位，实际存储的为0110 1001，十六进制是69,十进制是105
// console.log(buf);//69

//中文,UTF-8的中文，每个字占3个字节
let buf = Buffer.from('你好');
console.log(buf);