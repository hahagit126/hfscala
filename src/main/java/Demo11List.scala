object Demo11List {
  def main(args: Array[String]): Unit = {
    //1、List：底层是数组，可以存储重复的数据，有序的，不唯一的
    val l = List(1, 2, 3, 4, 5, 6, 1)
    println(l)
    println(l(1)) //通过下标获取数据
    println(l.head)
    println(l.last)
    println(l.length)
    println(l.contains(1))
    //循环
    l.foreach(i => println(i))

    //2、Set:无序且唯一
    val s = Set(1, 2, 3, 4, 5, 1, 2, 3)
    println(s)
    println(s.size) //获取长度
    println(s.head)
    println(s.last)

    //List和Set可以相互转换
    println(l.toSet)
    println(s.toList)

    //3、Map: kv结构的容器，key是唯一的，可以通过key获取value
    val user = Map("name" -> "张三", "age" -> 23, "sex" -> "男")
    println(user)
    println(user.get("name").get) //通过key获取value
    println(user("name")) //通过key获取value，当key不存在是会报错
    println(user.getOrElse("name", "默认值")) //通过key获取value，当key不存在是返回默认值

    println(user.head)
    println(user.last)
    println(user.toList)
    println(user.size)

    //循环字典
    for ((key, value) <- user) {
      println(f"$key: $value")
    }

    //4、tuple:固定长度的列表
    val t = (100, 200, 300, 400)
    //通过下划线获取内部的元素
    println(t._1)
    println(t._4)

    //5、Option:可选的值，有值或者None
    val opt = Option[Int](100)
    println(opt)
    //字段的get返回的是一个Option，如果key存在就是有值，如果key不存在就是None

    //通过模式匹配处理返回的值
    user.get("name1") match {
      case Some(value) => println(s"有值：$value")
      case None => println("key不存在")
    }
  }
}