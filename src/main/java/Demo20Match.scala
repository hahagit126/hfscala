object Demo20Match {
  def main(args: Array[String]): Unit = {
    /**
     * 模式匹配
     * 1、可以匹配基本数据类型
     * 2、可以匹配字符串
     * 3、匹配样例类
     * 4、可以匹配类型
     */

    //1、匹配基本数据类型
    val x = 100

    x match {
      case 100 => println("100")
      case 200 => println("200")
      case 300 => println("300")
      case _ => println("其他")
    }

    //2、匹配字符串
    val str = "shujia"
    str match {
      case "shujia" => println("shujia")
      case "scala" => println("scala")
      case "hadoop" => println("hadoop")
      case _ => println("其他")
    }

    //3、匹配样例类
    case class User(id: String, name: String, age: Int)
    val user = User("001", "张三", 23)
    user match {
      case User("001", "张三", 23) => println(user)
      case User("002", "李四", 23) => println(user)
      case User("003", "王五", 25) => println(user)
      case _ => println("其他")
    }

    //4、匹配类型
    val obj: Any = 3.14
    obj match {
      case i: Int => println(s"obj是一个Int类型：$i")
      case s: String => println(s"obj是一个String类型：$s")
      case f: Double => println(s"obj是一个Double类型：$f")
      case _ => println("其他类型")
    }

    //接收匹配的结果
    val o = obj match {
      case i: Int => i
      case s: String => s
      case f: Double => f
      case _ => obj
    }
    println(o)
  }
}
