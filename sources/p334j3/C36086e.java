package p334j3;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import p397l3.C42826i;

/* compiled from: FontRequest.java */
/* renamed from: j3.e */
/* loaded from: classes.dex */
public final class C36086e {

    /* renamed from: a */
    public final String f138373a;

    /* renamed from: b */
    public final String f138374b;

    /* renamed from: c */
    public final String f138375c;

    /* renamed from: d */
    public final List<List<byte[]>> f138376d;

    /* renamed from: e */
    public final int f138377e = 0;

    /* renamed from: f */
    public final String f138378f;

    public C36086e(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f138373a = (String) C42826i.m135060g(str);
        this.f138374b = (String) C42826i.m135060g(str2);
        this.f138375c = (String) C42826i.m135060g(str3);
        this.f138376d = (List) C42826i.m135060g(list);
        this.f138378f = m107970a(str, str2, str3);
    }

    /* renamed from: a */
    public final String m107970a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return str + FlightsConstants.MINUS_OPERATOR + str2 + FlightsConstants.MINUS_OPERATOR + str3;
    }

    /* renamed from: b */
    public List<List<byte[]>> m107971b() {
        return this.f138376d;
    }

    /* renamed from: c */
    public int m107972c() {
        return this.f138377e;
    }

    @NonNull
    /* renamed from: d */
    public String m107973d() {
        return this.f138378f;
    }

    @NonNull
    /* renamed from: e */
    public String m107974e() {
        return this.f138373a;
    }

    @NonNull
    /* renamed from: f */
    public String m107975f() {
        return this.f138374b;
    }

    @NonNull
    /* renamed from: g */
    public String m107976g() {
        return this.f138375c;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("FontRequest {mProviderAuthority: " + this.f138373a + ", mProviderPackage: " + this.f138374b + ", mQuery: " + this.f138375c + ", mCertificates:");
        for (int i14 = 0; i14 < this.f138376d.size(); i14++) {
            sb4.append(" [");
            List<byte[]> list = this.f138376d.get(i14);
            for (int i15 = 0; i15 < list.size(); i15++) {
                sb4.append(" \"");
                sb4.append(Base64.encodeToString(list.get(i15), 0));
                sb4.append("\"");
            }
            sb4.append(" ]");
        }
        sb4.append("}");
        sb4.append("mCertificatesArray: " + this.f138377e);
        return sb4.toString();
    }
}
