package com.hooshafzar.shahineq.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.hooshafzar.shahineq.activity.NormalActivity;

import java.lang.ref.WeakReference;


public class VolumeLevelReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
//        Toast.makeText(context, "BtReceiverConnected ", Toast.LENGTH_SHORT).show();
        try {
            int level = intent.getExtras().getInt("level",15);
            if(level>=0){
                WeakReference<NormalActivity> normalActivityReference = NormalActivity.instance;
                if(normalActivityReference!=null) {
                    NormalActivity normalActivity = normalActivityReference.get();
                    if (normalActivity != null) {
                        normalActivity.seekMaster.setProgress(level);
                    }
                }
            }
            Log.i("VolumeLevelReceiver","LEVEL = "+level);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }




}
