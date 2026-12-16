package roundtrip.importnegative

import roundtrip.defaultcapture.deferredValue
import roundtrip.inlineoperators.InlineOperator

fun illegalCrossinlineReturn(): Int {
    InlineOperator(0)[{ return 71 }, "crossinline"]
    return -1
}

fun illegalNoinlineReturn(): Int {
    deferredValue({}, 0, { return 72 })
    return -1
}
