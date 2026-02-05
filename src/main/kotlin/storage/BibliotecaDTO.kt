package storage

data class BibliotecaDTO(
    val cataleg: MutableList<LlibreDTO>,
    val lectors: MutableList<LectorDTO>,
    val prestecs: MutableList<PrestecDTO>
)
