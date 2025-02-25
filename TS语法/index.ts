const person = {
  name: '李四',
  age: 18
}

console.log(`我叫${person.name},今年${person.age}岁了`)

// 浏览器和node不认识ts
// 1.使用tsc命令，编译ts为js(该方法不是自动化实时编译)
// 可以使用tsc --init生成配置文件，并执行命令tsc --watch,就可以实时编译了

// 类型声明
let a: string
let b: number
let c: boolean

// 类型不对会直接报错，并且参数多传和少传都不行
function add(x: number, y: number): number {
  return x + y
}

// TS新增数据类型
// 1.any(任意，一旦设置了类型是any，就放弃了类型检查，什么类型都不写，默认是any)
let anydata: any
anydata = 99
anydata = 'hello'
// 注意 any 类型的变量可以赋值给任意类型的变量，因此会覆盖原来的数据类型，谨慎使用！

// unkown 未知类型，可以赋值任意类型的数据
// 与any的区别是不会出现上述的注意点，不能赋值给其他类型的变量，只能赋值给unkown类型的变量

let un: unknown
un = 99
un = 'hello'

let x: string
// x=un  //报错，unkown类型不能赋值给string类型

// 赋值方法一：
if (typeof un === 'string') {
  x = un
}

// 赋值方法二：(断言,有两种写法)
x = un as string
x = <string>un
// unkown类型的数据不能调用方法，因为不知道类型，比如toUpperCase()


// never
// 什么都不是，一旦赋值就报错，一般不用来定义变量，常用于限制函数返回值，代表什么都不返回，此时这个函数就不能正常结束
// 不能正常结束有两种情况，1.死循环，2.报错退出，通过throw抛出错误


// void，空
// 1.用于函数返回值，即返回undefined或者什么都不返回，同C语言的void


// 通过字面量声明变量
// 声明对象类型变量
let person1: {
  name: string
  age?: number
  // 索引签名,代表索引是字符串的任意类型，用于追加任意数量的属性或方法
  [key: string]: any
}

person1 = { name: 'tom', age: 18, gender: '男' }


// =>是函数的字面量
let count: (a: number, b: number) => number

count = function (a, b) {
  return a + b
}


// 声明数组
// let arr:string[]
// 或者使用泛型
let arr: Array<string>
arr = ['h', 'e']


// tuple元组
// tuple是一种形式，不是关键字，是一种特殊的数组，这个数组指定个数，指定类型

let arr2: [string, number?]
let arr3: [number, ...string[]]

arr2 = ['hello', 18]


// enum，枚举，可以定义一组命名的常量
// 将一组一组相关的值放在一起
// 常量枚举，前面加上const，只有用到的才会被编译，并且编译出的代码不会显示枚举，而是显示枚举的结果，减少代码量
const enum Direction {
  up,
  down,
  left,
  right
}


// type,给数据类型定义别名
type shuzi = number
// newclass可以是数字和字符串
type newclass = number | string
let sz: shuzi


// class类
// 修饰符：public，private，protected，readonly
class Person2 {
  // 加上public的属性可以在类内部，子类内部，类的外部都可以访问，是公共的，公开的
  public name: string
  public age: number
  constructor(name: string, age: number) {
    this.name = name
    this.age = age
  }

  // 加上protected，受保护的，这样只能在类的内部和子类的内部使用
  protected speak() {
    console.log(`我叫${this.name},今年${this.age}岁了`)
  }
}


// 属性的简写形式
class Person3 {
  // private,私有的，只能在类的内部访问
  constructor(public name: string, public age: number, private Id: number) { }
}


const p1 = new Person2('张三', 66)
console.log(p1)

// 由于speak方法受保护，不能在外面使用
// p1.speak()

class Student extends Person2 {
  grade: string
  constructor(name: string, age: number, grade: string) {
    // 调用父类的构造器
    super(name, age)
    this.grade = grade
  }
  study() {
    console.log("学习中······")
  }
  override speak() {
    console.log("我是学生")
  }
}

const s1 = new Student('王同学', 16, '高三')
s1.study()
console.log(s1.grade)


// 抽象类
// 不能实例化，只能用来 继承
abstract class Package {
  constructor(public weight: number) { }
  // 抽象方法,只是一种形式
  abstract calculate(): number
  // 具体方法
  printPackage() {
    console.log(`包裹重量为${this.weight}`)
  }
}


// interface 接口，只能定义格式，不能包含任何实现,用于规范类，对象，函数的格式
interface personinterface {
  name: string
  age: number
  speak:(n: number)=>void
  // 或者 speak(n:number):void，因为方法是特殊的属性
}

// implements 实现，实现personinterface的规范
// 只有规范类时要使用implements实现，规范对象和函数时都是当做数据类型使用 const container:interface=...
class person4 implements personinterface {
  constructor(public name: string, public age: number) { }
  speak(n: number): void {
    for (let i = 0; i < n; i++) {
      console.log(`我叫${this.name},今年${this.age}岁了`)
    }
  }
}

const p2=new person4('tom',18)
p2.speak(3)


// 泛型：动态指定类型,可以有多个
// 泛型可以自定义，T,U...随便写，因为它类似形参
function logdata<T,U>(data1:T,data2:U){
  console.log(data1)
  return data1||data2
}

// 可以在具体使用的声明类型，传入的类型可以是type，interface等等定义的高级类型，也可以不声明
logdata<number,string>(99,'hello')
logdata('hello',99)
// 泛型同样可以用于接口，对象
// interface personinterface<T>{},使用p:personinterface<number>=...



// 类型声明文件 xxx.d.ts
// 作用是为现有的JS库提供类型信息，使得这些JS代码可以获得类型检查和提示
import {fadd} from './external'
console.log(fadd(100,200))