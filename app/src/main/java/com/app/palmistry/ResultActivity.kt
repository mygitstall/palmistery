package com.app.palmistry


import coil.load
import coil.transform.RoundedCornersTransformation
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
//import com.bumptech.glide.Glide
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ResultActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout
    private lateinit var ivPalmPhoto: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        initViews()
        setupToolbar()
        loadImageFromIntent()
        setupViewPagerAndTabs()
    }

    private fun initViews() {
        ivPalmPhoto = findViewById(R.id.iv_palm_photo)
        viewPager = findViewById(R.id.viewPager)
        tabLayout = findViewById(R.id.tabLayout)
    }

    private fun setupToolbar() {
        val toolbar: com.google.android.material.appbar.MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun loadImageFromIntent() {
        val imageUriString = intent.getStringExtra("image_uri")
        imageUriString?.let {
            val uri = Uri.parse(it)
            ivPalmPhoto.load(uri) {
                crossfade(true)
                // centerCrop аналог через scaleType в XML,
                // либо можно добавить трансформацию:
                // transformations(RoundedCornersTransformation(16f))
            }
        }
    }
//    private fun loadImageFromIntent() {
//        val imageUriString = intent.getStringExtra("image_uri")
//        imageUriString?.let {
//            val uri = Uri.parse(it)
//            Glide.with(this)
//                .load(uri)
//                .centerCrop()
//                .into(ivPalmPhoto)
//        }
//    }

    private fun setupViewPagerAndTabs() {
        // Создаём три фрагмента
        val fragments = listOf(
            PalmReadingFragment.newInstance("present"),
            PalmReadingFragment.newInstance("future"),
            PalmReadingFragment.newInstance("tasks")
        )

        // Подключаем адаптер
        val adapter = ReadingPagerAdapter(this, fragments)
        viewPager.adapter = adapter

        // Связываем TabLayout с ViewPager2
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "НАСТОЯЩЕЕ"
                1 -> "БУДУЩЕЕ"
                2 -> "ЗАДАЧИ ЖИЗНИ"
                else -> ""
            }
        }.attach()
    }
}