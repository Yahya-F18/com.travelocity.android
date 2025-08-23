package nk3;

import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import mk3.C52410c;
import pk3.InterfaceC60503g;

/* compiled from: CCTDestination.java */
/* renamed from: nk3.a */
/* loaded from: classes10.dex */
public final class C55380a implements InterfaceC60503g {

    /* renamed from: c */
    public static final String f219258c;

    /* renamed from: d */
    public static final String f219259d;

    /* renamed from: e */
    public static final String f219260e;

    /* renamed from: f */
    public static final Set<C52410c> f219261f;

    /* renamed from: g */
    public static final C55380a f219262g;

    /* renamed from: h */
    public static final C55380a f219263h;

    /* renamed from: a */
    @NonNull
    public final String f219264a;

    /* renamed from: b */
    public final String f219265b;

    static {
        String strM172505a = C55384e.m172505a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f219258c = strM172505a;
        String strM172505a2 = C55384e.m172505a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f219259d = strM172505a2;
        String strM172505a3 = C55384e.m172505a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f219260e = strM172505a3;
        f219261f = Collections.unmodifiableSet(new HashSet(Arrays.asList(C52410c.m164858b("proto"), C52410c.m164858b(TypeaheadConstants.RESPONSE_FORMAT))));
        f219262g = new C55380a(strM172505a, null);
        f219263h = new C55380a(strM172505a2, strM172505a3);
    }

    public C55380a(@NonNull String str, String str2) {
        this.f219264a = str;
        this.f219265b = str2;
    }

    @NonNull
    /* renamed from: c */
    public static C55380a m172484c(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C55380a(str2, str3);
    }

    @Override // pk3.InterfaceC60503g
    /* renamed from: a */
    public Set<C52410c> mo172485a() {
        return f219261f;
    }

    /* renamed from: b */
    public byte[] m172486b() {
        String str = this.f219265b;
        if (str == null && this.f219264a == null) {
            return null;
        }
        String str2 = this.f219264a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    /* renamed from: d */
    public String m172487d() {
        return this.f219265b;
    }

    @NonNull
    /* renamed from: e */
    public String m172488e() {
        return this.f219264a;
    }

    @Override // pk3.InterfaceC60502f
    public byte[] getExtras() {
        return m172486b();
    }

    @Override // pk3.InterfaceC60502f
    @NonNull
    public String getName() {
        return "cct";
    }
}
