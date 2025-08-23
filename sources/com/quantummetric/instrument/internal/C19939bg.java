package com.quantummetric.instrument.internal;

import android.view.View;
import java.lang.reflect.Field;

/* renamed from: com.quantummetric.instrument.internal.bg */
/* loaded from: classes11.dex */
final class C19939bg extends C19965ce {
    public C19939bg(View view) {
        super(view);
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        try {
            View view = this.f67128E.get();
            if (view != null) {
                Object objM56169b = C19905aa.m56169b(view, "mColors");
                if (objM56169b == null && C19994df.f67414v) {
                    Field[] declaredFields = view.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= length) {
                            break;
                        }
                        Field field = declaredFields[i14];
                        if (field.getType() == int[].class) {
                            field.setAccessible(true);
                            objM56169b = field.get(view);
                            break;
                        }
                        i14++;
                    }
                }
                if (objM56169b instanceof int[]) {
                    this.f66794w.m57017a(180, (int[]) objM56169b);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
