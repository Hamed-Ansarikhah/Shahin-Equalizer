package com.hooshafzar.shahineq;

import android.app.Application;
import android.content.Intent;

import com.hooshafzar.shahineq.theme.ThemeManager;

public class EQApplication extends Application{
	@Override
    public void onCreate() {
		super.onCreate();
		try {
			ThemeManager.get().init(this);
			startService(new Intent(this, EQService.class));
		}catch (Exception e){
			e.printStackTrace();
		}
	}

}
