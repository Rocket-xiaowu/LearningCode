"use strict";
var __decorate = (this && this.__decorate) || function (decorators, target, key, desc) {
    var c = arguments.length, r = c < 3 ? target : desc === null ? desc = Object.getOwnPropertyDescriptor(target, key) : desc, d;
    if (typeof Reflect === "object" && typeof Reflect.decorate === "function") r = Reflect.decorate(decorators, target, key, desc);
    else for (var i = decorators.length - 1; i >= 0; i--) if (d = decorators[i]) r = (c < 3 ? d(r) : c > 3 ? d(target, key, r) : d(target, key)) || r;
    return c > 3 && r && Object.defineProperty(target, key, r), r;
};
var __param = (this && this.__param) || function (paramIndex, decorator) {
    return function (target, key) { decorator(target, key, paramIndex); }
};
function demo(target) {
    target.prototype.toString = function () {
        return JSON.stringify(this);
    };
    // seal封锁，即后面无法添加和修改
    Object.seal(target.prototype);
}
// 相当于是调用了demo函数，把person作为形参传入
let person = class person {
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
};
person = __decorate([
    demo
], person);
const p1 = new person('张三', 18);
console.log(p1.toString());
// 分为类装饰器，装饰器工厂，装饰器组合，属性装饰器，方法装饰器，访问装饰器和参数装饰器，上述是类装饰器
// 注意类装饰器无返回值或者返回undefined时，原来的类不会被替换，当返回新的类时，原来的类会被替换
// 装饰器工厂：返回装饰器的函数，可以为装饰器添加参数
// 需求：可以通过装饰器里的方法打印多遍，但是装饰器无法传递参数，所以装饰器工厂出现
// 即让装饰器返回一个装饰，这样就可以通过第一层装饰器传参，返回的装饰器来装饰类
function Loginfo(n = 1) {
    return function (target) {
        target.prototype.introduce = function () {
            for (let i = 0; i < n; i++) {
                console.log(`我执行的第${i + 1}次`);
            }
        };
    };
}
let person1 = class person1 {
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
    speak() {
        console.log('你好啊');
    }
};
person1 = __decorate([
    Loginfo(3)
], person1);
const p2 = new person1('张三', 20);
p2.introduce();
// 装饰器组合：当一个类有多个装饰器时，先由上而下执行装饰器工厂，在由下而上执行装饰器
// 属性装饰器
// 第一个参数对于静态属性来说是这个类本身，对于实例属性来说是原型对象，第二个参数是属性名
function Demo(target, propertyKey) {
    console.log(target, propertyKey);
}
class person2 {
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
}
__decorate([
    Demo
], person2.prototype, "name", void 0);
__decorate([
    Demo
], person2.prototype, "age", void 0);
__decorate([
    Demo
], person2, "school", void 0);
// 方法装饰器
// 有三个参数：
// 第一个装饰实例方法时是实例方法所在类的原型对象，装饰静态方法时是类本身
// 第二个是方法名
// 第三个是对方法的描述对象
function fn(target, propertyKey, descriptor) {
    console.log(target, propertyKey, descriptor);
}
class person3 {
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
    speak() {
        console.log('你好啊');
    }
    static isAdult(age) {
        return age >= 18;
    }
}
__decorate([
    fn
], person3.prototype, "speak", null);
__decorate([
    fn
], person3, "isAdult", null);
// 访问器装饰器:传递参数和方法装饰器一样，因为访问器也是通过方法实现的
// 访问器即通过set和get让外界可以访问某些属性或方法
function RangeValidate(min, max) {
    return function (target, propertyKey, descriptor) {
        // 储存原始set方法
        const origin = descriptor.set;
        // 重写set方法
        descriptor.set = function (value) {
            if (value < min || value > max) {
                // throw new Error(`${propertyKey}的值应该在${min}到${max}之间！`)
            }
            if (origin) {
                origin.call(this, value);
            }
        };
    };
}
class Weather {
    constructor(_temp) {
        this._temp = _temp;
    }
    set temp(value) {
        this._temp = value;
    }
    get temp() {
        return this._temp;
    }
}
__decorate([
    RangeValidate(-50, 50)
], Weather.prototype, "temp", null);
const w1 = new Weather(0);
w1.temp = 999;
console.log(w1.temp);
// 参数装饰器：前两个参数同上，最后一个参数是参数的索引
// 需求：定义 ⽅法 装饰器 Validate ，同时搭配 参数 装饰器 NotNumber ，来对 speak ⽅法的参数类型进⾏限制
function NotNumber(target, propertyKey, parameterIndex) {
    // 初始化或获取当前⽅法的参数索引列表
    let notNumberArr = target[`__notNumber_${propertyKey}`] || [];
    // 将当前参数索引添加到列表中
    notNumberArr.push(parameterIndex);
    // 将列表存储回⽬标对象
    target[`__notNumber_${propertyKey}`] = notNumberArr;
}
// ⽅法装饰器定义
function Validate(target, propertyKey, descriptor) {
    const method = descriptor.value;
    descriptor.value = function (...args) {
        // 获取被标记为不能为空的参数索引列表
        const notNumberArr = target[`__notNumber_${propertyKey}`] || [];
        // 检查参数是否为 null 或 undefined
        for (const index of notNumberArr) {
            if (typeof args[index] === 'number') {
                throw new Error(`⽅法 ${propertyKey} 中索引为 ${index} 的参数不能是数字！`);
            }
        }
        // 调⽤原始⽅法
        return method.apply(this, args);
    };
    return descriptor;
}
// 类定义
class Student {
    constructor(name) {
        this.name = name;
    }
    speak(message1, mesage2) {
        console.log(`${this.name}想对说：${message1}，${mesage2}`);
    }
}
__decorate([
    Validate,
    __param(0, NotNumber)
], Student.prototype, "speak", null);
// 使⽤
const s1 = new Student("张三");
s1.speak(100, 200);
