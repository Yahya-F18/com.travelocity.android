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
/* renamed from: bl3.b */
/* loaded from: classes10.dex */
public final class C6705b extends AbstractC6711g {

    /* renamed from: b */
    public final C6729y f35142b;

    /* renamed from: c */
    public final Uri f35143c;

    /* renamed from: d */
    public final String f35144d;

    /* renamed from: e */
    public final String f35145e;

    /* renamed from: f */
    public final AbstractC55507l0 f35146f;

    /* renamed from: g */
    public final AbstractC55507l0 f35147g;

    /* renamed from: h */
    public final AbstractC55507l0 f35148h;

    /* renamed from: i */
    public final int f35149i;

    /* renamed from: j */
    public final Long f35150j;

    /* renamed from: k */
    public final C6707c f35151k;

    /* renamed from: l */
    public final Long f35152l;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.b$a */
    public static final class a {

        /* renamed from: b */
        public Uri f35154b;

        /* renamed from: c */
        public String f35155c;

        /* renamed from: d */
        public String f35156d;

        /* renamed from: h */
        public int f35160h;

        /* renamed from: i */
        public Long f35161i;

        /* renamed from: j */
        public C6707c f35162j;

        /* renamed from: k */
        public Long f35163k;

        /* renamed from: a */
        public final C6727w f35153a = new C6727w();

        /* renamed from: e */
        public final AbstractC55507l0.a f35157e = AbstractC55507l0.m172898s();

        /* renamed from: f */
        public final AbstractC55507l0.a f35158f = AbstractC55507l0.m172898s();

        /* renamed from: g */
        public final AbstractC55507l0.a f35159g = AbstractC55507l0.m172898s();

        @NonNull
        /* renamed from: a */
        public a m29056a(@NonNull C6714j c6714j) {
            this.f35153a.m29125a(c6714j);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C6705b m29057b() {
            return new C6705b(this, null);
        }

        @NonNull
        /* renamed from: c */
        public a m29058c(@NonNull Uri uri) {
            this.f35154b = uri;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m29059d(@NonNull String str) {
            this.f35156d = str;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public a m29060e(@NonNull String str) {
            this.f35155c = str;
            return this;
        }
    }

    public /* synthetic */ C6705b(a aVar, C6719o c6719o) {
        super(39);
        this.f35142b = new C6729y(aVar.f35153a, null);
        this.f35143c = aVar.f35154b;
        this.f35144d = aVar.f35155c;
        this.f35145e = aVar.f35156d;
        this.f35146f = aVar.f35157e.m172910k();
        this.f35147g = aVar.f35158f.m172910k();
        this.f35148h = aVar.f35159g.m172910k();
        this.f35149i = aVar.f35160h;
        this.f35150j = aVar.f35161i;
        this.f35151k = aVar.f35162j;
        this.f35152l = aVar.f35163k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bl3.AbstractC6711g
    @NonNull
    /* renamed from: b */
    public final Bundle mo29044b() {
        Bundle bundleMo29044b = super.mo29044b();
        bundleMo29044b.putBundle("A", this.f35142b.m29126a());
        Uri uri = this.f35143c;
        if (uri != null) {
            bundleMo29044b.putParcelable("B", uri);
        }
        String str = this.f35144d;
        if (str != null) {
            bundleMo29044b.putString("C", str);
        }
        String str2 = this.f35145e;
        if (str2 != null) {
            bundleMo29044b.putString("D", str2);
        }
        if (!this.f35146f.isEmpty()) {
            bundleMo29044b.putStringArray("E", (String[]) this.f35146f.toArray(new String[0]));
        }
        if (!this.f35147g.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            AbstractC55507l0 abstractC55507l0 = this.f35147g;
            int size = abstractC55507l0.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(((C6707c) abstractC55507l0.get(i14)).m29061a());
            }
            bundleMo29044b.putParcelableArrayList("F", arrayList);
        }
        if (!this.f35148h.isEmpty()) {
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f35148h);
            bundleMo29044b.putIntegerArrayList("G", arrayList2);
        }
        int i15 = this.f35149i;
        if (i15 != 0) {
            bundleMo29044b.putInt("H", i15);
        }
        Long l14 = this.f35150j;
        if (l14 != null) {
            bundleMo29044b.putLong("I", l14.longValue());
        }
        C6707c c6707c = this.f35151k;
        if (c6707c != null) {
            bundleMo29044b.putParcelable("J", c6707c.m29061a());
        }
        Long l15 = this.f35152l;
        if (l15 != null) {
            bundleMo29044b.putLong("K", l15.longValue());
        }
        return bundleMo29044b;
    }
}
