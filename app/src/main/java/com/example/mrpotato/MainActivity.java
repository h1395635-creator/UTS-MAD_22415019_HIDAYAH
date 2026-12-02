package com.example.mrpotato;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity bertugas menampilkan identitas mahasiswa serta mengatur
 * tampil dan sembunyinya setiap bagian tubuh karakter MrPotato melalui CheckBox.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG_LOG = "MrPotatoLog";

    // Deklarasi komponen CheckBox untuk setiap bagian tubuh
    private CheckBox cbHat, cbEyebrows, cbEyes, cbGlasses, cbNose,
            cbMouth, cbMustache, cbEars, cbArms, cbShoes;

    // Deklarasi komponen ImageView untuk lapisan gambar MrPotato
    private ImageView imgHat, imgEyebrows, imgEyes, imgGlasses, imgNose,
            imgMouth, imgMustache, imgEars, imgArms, imgShoes;

    // Penanda agar Toast tidak muncul 10 kali berturut-turut saat tombol massal ditekan
    private boolean sedangUpdateMassal = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG_LOG, "onCreate: Activity dibuat dan layout dimuat");

        inisialisasiView();
        pasangSemuaListener();
        aturTombolBonus();
    }

    /**
     * Menghubungkan seluruh variabel Java dengan ID komponen pada layout XML.
     */
    private void inisialisasiView() {
        cbHat = findViewById(R.id.cbHat);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbEyes = findViewById(R.id.cbEyes);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbNose = findViewById(R.id.cbNose);
        cbMouth = findViewById(R.id.cbMouth);
        cbMustache = findViewById(R.id.cbMustache);
        cbEars = findViewById(R.id.cbEars);
        cbArms = findViewById(R.id.cbArms);
        cbShoes = findViewById(R.id.cbShoes);

        imgHat = findViewById(R.id.imgHat);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgEyes = findViewById(R.id.imgEyes);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgNose = findViewById(R.id.imgNose);
        imgMouth = findViewById(R.id.imgMouth);
        imgMustache = findViewById(R.id.imgMustache);
        imgEars = findViewById(R.id.imgEars);
        imgArms = findViewById(R.id.imgArms);
        imgShoes = findViewById(R.id.imgShoes);
    }

    /**
     * Memasang listener perubahan status pada setiap CheckBox secara terstruktur.
     */
    private void pasangSemuaListener() {
        hubungkanKontrolBagian(cbHat, imgHat, getString(R.string.label_hat));
        hubungkanKontrolBagian(cbEyebrows, imgEyebrows, getString(R.string.label_eyebrows));
        hubungkanKontrolBagian(cbEyes, imgEyes, getString(R.string.label_eyes));
        hubungkanKontrolBagian(cbGlasses, imgGlasses, getString(R.string.label_glasses));
        hubungkanKontrolBagian(cbNose, imgNose, getString(R.string.label_nose));
        hubungkanKontrolBagian(cbMouth, imgMouth, getString(R.string.label_mouth));
        hubungkanKontrolBagian(cbMustache, imgMustache, getString(R.string.label_mustache));
        hubungkanKontrolBagian(cbEars, imgEars, getString(R.string.label_ears));
        hubungkanKontrolBagian(cbArms, imgArms, getString(R.string.label_arms));
        hubungkanKontrolBagian(cbShoes, imgShoes, getString(R.string.label_shoes));
    }

    /**
     * Mengatur visibilitas ImageView, Toast, dan Log.d ketika status CheckBox berubah.
     */
    private void hubungkanKontrolBagian(CheckBox checkBox, ImageView gambarBagian, String namaBagian) {
        // Pastikan kondisi awal sesuai dengan status centang CheckBox
        gambarBagian.setVisibility(checkBox.isChecked() ? View.VISIBLE : View.INVISIBLE);

        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            gambarBagian.setVisibility(isChecked ? View.VISIBLE : View.INVISIBLE);

            String statusTeks = isChecked
                    ? getString(R.string.status_tampil)
                    : getString(R.string.status_sembunyi);
            String pesan = getString(R.string.format_toast, namaBagian, statusTeks);

            Log.d(TAG_LOG, "Perubahan CheckBox -> " + pesan);

            if (!sedangUpdateMassal) {
                Toast.makeText(MainActivity.this, pesan, Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Mengatur aksi tombol bonus Tampilkan Semua dan Sembunyikan Semua.
     */
    private void aturTombolBonus() {
        Button btnTampilkanSemua = findViewById(R.id.btnTampilkanSemua);
        Button btnSembunyikanSemua = findViewById(R.id.btnSembunyikanSemua);

        btnTampilkanSemua.setOnClickListener(v -> ubahSemuaBagian(true));
        btnSembunyikanSemua.setOnClickListener(v -> ubahSemuaBagian(false));
    }

    private void ubahSemuaBagian(boolean tampilkan) {
        CheckBox[] daftarCheckBox = {
                cbHat, cbEyebrows, cbEyes, cbGlasses, cbNose,
                cbMouth, cbMustache, cbEars, cbArms, cbShoes
        };

        sedangUpdateMassal = true;
        for (CheckBox cb : daftarCheckBox) {
            cb.setChecked(tampilkan);
        }
        sedangUpdateMassal = false;

        int idPesan = tampilkan ? R.string.btn_tampilkan_semua : R.string.btn_sembunyikan_semua;
        Toast.makeText(this, idPesan, Toast.LENGTH_SHORT).show();
        Log.d(TAG_LOG, "Tombol massal ditekan: " + getString(idPesan));
    }

    // Pencatatan siklus hidup Activity untuk pemantauan di Logcat
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG_LOG, "onStart: Activity mulai terlihat di layar");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG_LOG, "onResume: Activity siap menerima interaksi pengguna");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG_LOG, "onPause: Activity dijeda sementara");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG_LOG, "onStop: Activity tidak lagi terlihat");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG_LOG, "onDestroy: Activity dihapus dari memori");
    }
}