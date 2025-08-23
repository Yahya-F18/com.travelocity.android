package com.salesforce.marketingcloud.internal;

import androidx.annotation.NonNull;
import java.util.Locale;

/* renamed from: com.salesforce.marketingcloud.internal.g */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC20158g implements Runnable {

    /* renamed from: a */
    public final String f68782a;

    public AbstractRunnableC20158g(@NonNull String str, Object... objArr) {
        this.f68782a = "mcsdk_" + String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public abstract void mo57602a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f68782a);
        try {
            mo57602a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
