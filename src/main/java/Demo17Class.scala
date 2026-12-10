object Demo17Class {
  def main(args: Array[String]): Unit = {
    //创建类的对象
    val stu = new Student("张三", 23, "一班", "男")
    println(stu)
    //调用方法
    stu.reName("李四")
    println(stu)

    //创建初始点
    val point = new Point(0, 0)
    println(point)
    point.move(-10, 10)
    println(point)

    val point2 = new Point(0, 0)
    point2.move(-10, 10)

    //比较两个位置是否一致
    println(point.isEqual(point2))
  }
}

//定义类，类是对事物的一种抽象
class Student(name: String, age: Int, clazz: String, sex: String) {
  var _name: String = name
  var _age: Int = age
  var _clazz: String = clazz
  var _sex: String = sex

  //在print使用会自动执行的方法
  override def toString: String = f"${_name},${_age},${_clazz},${_sex}"

  //定义其他的方法
  def reName(name: String): Unit = {
    _name = name
  }
}


//extends：继承父类的方法和属性，如果是抽象方法，在子类中需要实现
class Point(x: Float, y: Float) extends Equal {

  //private :私有化变量，外部不能修改
  private var _x: Float = x
  private var _y: Float = y

  def move(xm: Float, ym: Float): Unit = {
    _x += xm
    _y += ym
  }

  override def toString: String = s"x:${_x},y:${_y}"

  //实现父类方法
  override def isEqual(p: Point): Boolean = {
    //实现两个点的比较逻辑
    p._x == _x && p._y == _y
  }
}

// 特征特征，
trait Equal {
  //定义抽象方法
  def isEqual(x: Point): Boolean
}