import scala.collection.mutable
import scala.collection.mutable.ListBuffer
import scala.collection.mutable

object Demo15List {
  def main(args: Array[String]): Unit = {
    /**
     * 可变集合,比不可变集合多个增删改的方法
     */

    //1、ListBuffer:可变List
    val listBuffer = ListBuffer[Int]()

    //插入一个元素
    listBuffer.append(100)
    listBuffer += 200

    //插入多个元素
    listBuffer.appendAll(List(1, 2, 3))
    listBuffer ++= List(4, 5, 6, 7)

    println(listBuffer)

    //删除对应下标的元素
    listBuffer.remove(2)
    println(listBuffer)
    //删除对应下标的元素
    listBuffer -= 3
    println(listBuffer)

    //修改元素
    listBuffer(1) = 1000
    listBuffer.update(0, 200)
    println(listBuffer)

    //2、HashSet:可变Set
    val hashSet = mutable.HashSet[Int]()
    //增加元素
    hashSet += 1
    hashSet += 2
    hashSet ++= List(100, 2, 3, 4)
    println(hashSet)

    //删除元素,按照元素的值进行删除
    hashSet -= 100
    println(hashSet)

    //3、HashMap:可变map
    val hashMap = mutable.HashMap[String, String]()
    //插入元素
    hashMap.put("name", "张三")
    hashMap += ("age" -> "23")
    hashMap("sex") = "男"

    println(hashMap)
    //删除元素
    hashMap.remove("age")
    hashMap -= "sex"

    //更新
    hashMap.update("name","张三1")
    hashMap("name") = "张三2"
    println(hashMap)


    //将可变集合转化成不可变几个
    println(listBuffer.toList)
    println(hashSet.toSet)
    println(hashMap.toMap)
  }
}
