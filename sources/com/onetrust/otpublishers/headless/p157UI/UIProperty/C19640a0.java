package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19620c;
import java.util.ArrayList;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.a0 */
/* loaded from: classes11.dex */
public class C19640a0 {

    /* renamed from: a */
    public String f65245a;

    /* renamed from: b */
    public String f65246b;

    /* renamed from: c */
    public String f65247c;

    /* renamed from: d */
    public boolean f65248d;

    /* renamed from: e */
    public C19643c f65249e = new C19643c();

    /* renamed from: f */
    public C19643c f65250f = new C19643c();

    /* renamed from: g */
    public C19648f f65251g = new C19648f();

    /* renamed from: h */
    public ArrayList<C19620c> f65252h = new ArrayList<>();

    @NonNull
    /* renamed from: a */
    public ArrayList<C19620c> m55619a() {
        return this.f65252h;
    }

    public String toString() {
        return "OTConsentPreferencesUIProperty{show='" + this.f65245a + "', backgroundColor='" + ((String) null) + "', titleTextProperty=" + this.f65249e.toString() + ", descriptionTextProperty=" + this.f65250f.toString() + ", showOTLogo=" + this.f65248d + ", saveChoicesButtonProperty=" + this.f65251g.toString() + ", otConsentPreferencesPurposeModelHashSet=" + this.f65252h + '}';
    }
}
