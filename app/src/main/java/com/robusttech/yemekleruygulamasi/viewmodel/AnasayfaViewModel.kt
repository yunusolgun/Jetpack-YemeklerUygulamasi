package com.robusttech.yemekleruygulamasi.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.robusttech.yemekleruygulamasi.entitiy.Yemekler
import com.robusttech.yemekleruygulamasi.repo.YemeklerDaoRepository

class AnasayfaViewModel : ViewModel() {
    var yemeklerListesi = MutableLiveData<List<Yemekler>>()
    var yrepo = YemeklerDaoRepository()

    init {
        yemekleriYukle()
        yemeklerListesi = yrepo.yemekleriGetir()
    }

    fun yemekleriYukle() {
        yrepo.tumYemekleriAl()
    }


}