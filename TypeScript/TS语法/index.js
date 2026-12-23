"use strict";
var __extends = (this && this.__extends) || (function () {
    var extendStatics = function (d, b) {
        extendStatics = Object.setPrototypeOf ||
            ({ __proto__: [] } instanceof Array && function (d, b) { d.__proto__ = b; }) ||
            function (d, b) { for (var p in b) if (Object.prototype.hasOwnProperty.call(b, p)) d[p] = b[p]; };
        return extendStatics(d, b);
    };
    return function (d, b) {
        if (typeof b !== "function" && b !== null)
            throw new TypeError("Class extends value " + String(b) + " is not a constructor or null");
        extendStatics(d, b);
        function __() { this.constructor = d; }
        d.prototype = b === null ? Object.create(b) : (__.prototype = b.prototype, new __());
    };
})();
Object.defineProperty(exports, "__esModule", { value: true });
var person = {
    name: '李四',
    age: 18
};
console.log("\u6211\u53EB".concat(person.name, ",\u4ECA\u5E74").concat(person.age, "\u5C81\u4E86"));
// 浏览器和node不认识ts
// 1.使用tsc命令，编译ts为js(该方法不是自动化实时编译)
// 可以使用tsc --init生成配置文件，并执行命令tsc --watch,就可以实时编译了
// 类型声明
var a;
var b;
var c;
// 类型不对会直接报错，并且参数多传和少传都不行
function add(x, y) {
    return x + y;
}
// TS新增数据类型
// 1.any(任意，一旦设置了类型是any，就放弃了类型检查，什么类型都不写，默认是any)
var anydata;
anydata = 99;
anydata = 'hello';
// 注意 any 类型的变量可以赋值给任意类型的变量，因此会覆盖原来的数据类型，谨慎使用！
// unkown 未知类型，可以赋值任意类型的数据
// 与any的区别是不会出现上述的注意点，不能赋值给其他类型的变量，只能赋值给unkown类型的变量
var un;
un = 99;
un = 'hello';
var x;
// x=un  //报错，unkown类型不能赋值给string类型
// 赋值方法一：
if (typeof un === 'string') {
    x = un;
}
// 赋值方法二：(断言,有两种写法)
x = un;
x = un;
// unkown类型的数据不能调用方法，因为不知道类型，比如toUpperCase()
// never
// 什么都不是，一旦赋值就报错，一般不用来定义变量，常用于限制函数返回值，代表什么都不返回，此时这个函数就不能正常结束
// 不能正常结束有两种情况，1.死循环，2.报错退出，通过throw抛出错误
// void，空
// 1.用于函数返回值，即返回undefined或者什么都不返回，同C语言的void
// 通过字面量声明变量
// 声明对象类型变量
var person1;
person1 = { name: 'tom', age: 18, gender: '男' };
// =>是函数的字面量
var count;
count = function (a, b) {
    return a + b;
};
// 声明数组
// let arr:string[]
// 或者使用泛型
var arr;
arr = ['h', 'e'];
// tuple元组
// tuple是一种形式，不是关键字，是一种特殊的数组，这个数组指定个数，指定类型
var arr2;
var arr3;
arr2 = ['hello', 18];
var sz;
// class类
// 修饰符：public，private，protected，readonly
var Person2 = /** @class */ (function () {
    function Person2(name, age) {
        this.name = name;
        this.age = age;
    }
    // 加上protected，受保护的，这样只能在类的内部和子类的内部使用
    Person2.prototype.speak = function () {
        console.log("\u6211\u53EB".concat(this.name, ",\u4ECA\u5E74").concat(this.age, "\u5C81\u4E86"));
    };
    return Person2;
}());
// 属性的简写形式
var Person3 = /** @class */ (function () {
    // private,私有的，只能在类的内部访问
    function Person3(name, age, Id) {
        this.name = name;
        this.age = age;
        this.Id = Id;
    }
    return Person3;
}());
var p1 = new Person2('张三', 66);
console.log(p1);
// 由于speak方法受保护，不能在外面使用
// p1.speak()
var Student = /** @class */ (function (_super) {
    __extends(Student, _super);
    function Student(name, age, grade) {
        // 调用父类的构造器
        var _this = _super.call(this, name, age) || this;
        _this.grade = grade;
        return _this;
    }
    Student.prototype.study = function () {
        console.log("学习中······");
    };
    Student.prototype.speak = function () {
        console.log("我是学生");
    };
    return Student;
}(Person2));
var s1 = new Student('王同学', 16, '高三');
s1.study();
console.log(s1.grade);
// 抽象类
// 不能实例化，只能用来 继承
var Package = /** @class */ (function () {
    function Package(weight) {
        this.weight = weight;
    }
    // 具体方法
    Package.prototype.printPackage = function () {
        console.log("\u5305\u88F9\u91CD\u91CF\u4E3A".concat(this.weight));
    };
    return Package;
}());
// implements 实现，实现personinterface的规范
// 只有规范类时要使用implements实现，规范对象和函数时都是当做数据类型使用 const container:interface=...
var person4 = /** @class */ (function () {
    function person4(name, age) {
        this.name = name;
        this.age = age;
    }
    person4.prototype.speak = function (n) {
        for (var i = 0; i < n; i++) {
            console.log("\u6211\u53EB".concat(this.name, ",\u4ECA\u5E74").concat(this.age, "\u5C81\u4E86"));
        }
    };
    return person4;
}());
var p2 = new person4('tom', 18);
p2.speak(3);
// 泛型：动态指定类型,可以有多个
// 泛型可以自定义，T,U...随便写，因为它类似形参
function logdata(data1, data2) {
    console.log(data1);
    return data1 || data2;
}
// 可以在具体使用的声明类型，传入的类型可以是type，interface等等定义的高级类型，也可以不声明
logdata(99, 'hello');
logdata('hello', 99);
// 泛型同样可以用于接口，对象
// interface personinterface<T>{},使用p:personinterface<number>=...
// 类型声明文件 xxx.d.ts
// 作用是为现有的JS库提供类型信息，使得这些JS代码可以获得类型检查和提示
var external_1 = require("./external");
console.log((0, external_1.fadd)(100, 200));
