package com.example.data

import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val mnemDao: MnemDao,
    private val contextStateDao: ContextStateDao
) {
    val allMnems: Flow<List<Mnem>> = mnemDao.getAllMnems()
    val allContexts: Flow<List<ContextState>> = contextStateDao.getAllContexts()

    suspend fun insertMnem(mnem: Mnem) {
        mnemDao.insertMnem(mnem)
    }

    suspend fun deleteMnem(id: Int) {
        mnemDao.deleteMnemById(id)
    }

    suspend fun insertContext(context: ContextState) {
        contextStateDao.insertContext(context)
    }
}
