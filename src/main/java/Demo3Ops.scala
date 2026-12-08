object Demo3Ops {
  def main(args: Array[String]): Unit = {
    // 1、算数运算符
    val x = 100
    val y = 20
    println(x + y)
    println(x - y)
    println(x * y)
    println(x / y)
    println(x % y)
    println("=" * 100)
    // 2、关系运算符
    println(x == y)
    println(x != y)
    println(x >= y)
    println(x <= y)
    println(x < y)

    println("=" * 100)

    // 3、逻辑运算符
    val a = true
    val b = false
    println(a && b)
    println(a || b)
    println(!(a || b))
    println("=" * 100)
    // 4、位运算
    val i = 60
    val j = 13
    // toBinaryString;打印变量的二进制字符串
    println(i.toBinaryString)
    println(j.toBinaryString)
    println(i & j )  //与
    println((i | j).toBinaryString) //或
    println(i ^ j ) //异
    println((~i).toBinaryString) //按位取反
    println(i >> 1 ) //左移
    println(i >> 2 )
    println(i << 1 )
    println(i << 2 ) //右移
    println("=" * 100)
    // 5、赋值运算符
    var c = 100
    c = c + 100
    println(c)
    c += 100
    println(c)
    c -= 100
    println(c)
    c *= 100
    println(c)
    c /= 100
    println(c)
    c >>= 1
    println(c)

  }
}
