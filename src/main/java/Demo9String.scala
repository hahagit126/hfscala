object Demo9String {
  def main(args: Array[String]): Unit = {

    //定义字符串，字符串的底层是字符数组
    val name = "张三"
    val name1: String = "lisi"

    //字符串方法
    println(name.length) // 获取字符串的长度
    println(name1.toUpperCase) // 转化成大写字符
    println("SHUJIA".toLowerCase) // 转化成大写字符
    println(name.contains("张")) //是否包含字符串
    println(name.equals("张三")) //判断字符串是否一样
    println(name.substring(1, 2)) //字符串截取

    val names = "张三,李四,王五"
    println(names.split(",").toList) //字符串分割

    println(name.head) //取第一个字符串
    println(name.last) //取最后一个字符串
    println("=" * 100)

    //字符串拼接
    val name2 = "张三"
    val age = 23
    val clazz = "文科一班"
    val sex = "男"

    val userInfo = name2 + "," + age + "," + clazz + "," + sex
    println(userInfo)

    val userInfo2 = f"${name2}|$age|$clazz|$sex"
    println(userInfo2)
  }
}