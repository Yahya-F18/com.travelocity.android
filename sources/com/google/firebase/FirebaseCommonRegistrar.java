package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import dp3.C22890c;
import dp3.C22892e;
import dp3.C22895h;
import eo3.C25362f;
import hn3.C32502c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* renamed from: a */
    public static /* synthetic */ String m53270a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m53274e(installerPackageName) : "";
    }

    /* renamed from: b */
    public static /* synthetic */ String m53271b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    /* renamed from: c */
    public static /* synthetic */ String m53272c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* renamed from: d */
    public static /* synthetic */ String m53273d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    /* renamed from: e */
    public static String m53274e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C22890c.m67053b());
        arrayList.add(C25362f.m75239g());
        arrayList.add(C22895h.m67060b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(C22895h.m67060b("fire-core", "21.0.0"));
        arrayList.add(C22895h.m67060b("device-name", m53274e(Build.PRODUCT)));
        arrayList.add(C22895h.m67060b("device-model", m53274e(Build.DEVICE)));
        arrayList.add(C22895h.m67060b("device-brand", m53274e(Build.BRAND)));
        arrayList.add(C22895h.m67061c("android-target-sdk", new C22895h.a() { // from class: com.google.firebase.g
            @Override // dp3.C22895h.a
            /* renamed from: a */
            public final String mo53313a(Object obj) {
                return FirebaseCommonRegistrar.m53272c((Context) obj);
            }
        }));
        arrayList.add(C22895h.m67061c("android-min-sdk", new C22895h.a() { // from class: com.google.firebase.h
            @Override // dp3.C22895h.a
            /* renamed from: a */
            public final String mo53313a(Object obj) {
                return FirebaseCommonRegistrar.m53271b((Context) obj);
            }
        }));
        arrayList.add(C22895h.m67061c("android-platform", new C22895h.a() { // from class: com.google.firebase.i
            @Override // dp3.C22895h.a
            /* renamed from: a */
            public final String mo53313a(Object obj) {
                return FirebaseCommonRegistrar.m53273d((Context) obj);
            }
        }));
        arrayList.add(C22895h.m67061c("android-installer", new C22895h.a() { // from class: com.google.firebase.j
            @Override // dp3.C22895h.a
            /* renamed from: a */
            public final String mo53313a(Object obj) {
                return FirebaseCommonRegistrar.m53270a((Context) obj);
            }
        }));
        String strM67057a = C22892e.m67057a();
        if (strM67057a != null) {
            arrayList.add(C22895h.m67060b("kotlin", strM67057a));
        }
        return arrayList;
    }
}
