object Demo18CaseClass {
  def main(args: Array[String]): Unit = {
    //创建对象
    val user1 = User("001", "张三", 23)
    println(user1)

    //获取对象的属性
    println(user1.name)
    println(user1.age)
    println(user1.id)
  }
}

//定义样例类，可以简化属性和方法的定义
case class User(id: String, name: String, age: Int)