package bl3;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.i */
/* loaded from: classes10.dex */
public final class C6713i extends AbstractC6711g {

    /* renamed from: b */
    public final C6729y f35182b;

    /* renamed from: c */
    public final Uri f35183c;

    /* renamed from: d */
    public final String f35184d;

    /* renamed from: e */
    public final String f35185e;

    /* renamed from: f */
    public final AbstractC55507l0 f35186f;

    /* renamed from: g */
    public final AbstractC55507l0 f35187g;

    /* renamed from: h */
    public final AbstractC55507l0 f35188h;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.i$a */
    public static final class a {

        /* renamed from: b */
        public Uri f35190b;

        /* renamed from: c */
        public String f35191c;

        /* renamed from: d */
        public String f35192d;

        /* renamed from: a */
        public final C6727w f35189a = new C6727w();

        /* renamed from: e */
        public final AbstractC55507l0.a f35193e = AbstractC55507l0.m172898s();

        /* renamed from: f */
        public final AbstractC55507l0.a f35194f = AbstractC55507l0.m172898s();

        /* renamed from: g */
        public final AbstractC55507l0.a f35195g = AbstractC55507l0.m172898s();

        @NonNull
        /* renamed from: a */
        public a m29084a(@NonNull C6714j c6714j) {
            this.f35189a.m29125a(c6714j);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C6713i m29085b() {
            return new C6713i(this, null);
        }

        @NonNull
        /* renamed from: c */
        public a m29086c(@NonNull Uri uri) {
            this.f35190b = uri;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m29087d(@NonNull String str) {
            this.f35192d = str;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public a m29088e(@NonNull String str) {
            this.f35191c = str;
            return this;
        }
    }

    public /* synthetic */ C6713i(a aVar, C6704a0 c6704a0) {
        super(36);
        this.f35182b = new C6729y(aVar.f35189a, null);
        this.f35183c = aVar.f35190b;
        this.f35184d = aVar.f35191c;
        this.f35185e = aVar.f35192d;
        this.f35186f = aVar.f35193e.m172910k();
        this.f35187g = aVar.f35194f.m172910k();
        this.f35188h = aVar.f35195g.m172910k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bl3.AbstractC6711g
    @NonNull
    /* renamed from: b */
    public final Bundle mo29044b() {
        Bundle bundleMo29044b = super.mo29044b();
        bundleMo29044b.putBundle("A", this.f35182b.m29126a());
        Uri uri = this.f35183c;
        if (uri != null) {
            bundleMo29044b.putParcelable("B", uri);
        }
        String str = this.f35184d;
        if (str != null) {
            bundleMo29044b.putString("C", str);
        }
        String str2 = this.f35185e;
        if (str2 != null) {
            bundleMo29044b.putString("D", str2);
        }
        if (!this.f35186f.isEmpty()) {
            bundleMo29044b.putStringArray("E", (String[]) this.f35186f.toArray(new String[0]));
        }
        if (!this.f35187g.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            AbstractC55507l0 abstractC55507l0 = this.f35187g;
            int size = abstractC55507l0.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(((C6707c) abstractC55507l0.get(i14)).m29061a());
            }
            bundleMo29044b.putParcelableArrayList("F", arrayList);
        }
        if (!this.f35188h.isEmpty()) {
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f35188h);
            bundleMo29044b.putIntegerArrayList("G", arrayList2);
        }
        return bundleMo29044b;
    }
}
