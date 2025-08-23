package com.quantummetric.instrument.internal;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* renamed from: com.quantummetric.instrument.internal.ab */
/* loaded from: classes11.dex */
public final class C19906ab {
    /* renamed from: a */
    public static void m56170a() {
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ab.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C19906ab.m56172c()) {
                    C20012dx.m57161a(-43, "", null, new C19991dc[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m56172c() {
        Process processExec;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
        try {
            z = bufferedReader.readLine() != null;
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Throwable unused5) {
                }
            }
            if (processExec != null) {
                processExec.destroy();
            }
            return z;
        }
        processExec.destroy();
        return z;
    }
}
