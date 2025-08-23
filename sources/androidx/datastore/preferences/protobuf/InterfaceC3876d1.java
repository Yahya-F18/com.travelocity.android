package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3890i0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: Reader.java */
/* renamed from: androidx.datastore.preferences.protobuf.d1 */
/* loaded from: classes.dex */
public interface InterfaceC3876d1 {
    /* renamed from: A */
    int mo17126A() throws IOException;

    /* renamed from: B */
    void mo17127B(List<Long> list) throws IOException;

    /* renamed from: C */
    void mo17128C(List<Integer> list) throws IOException;

    /* renamed from: D */
    int mo17129D() throws IOException;

    /* renamed from: E */
    long mo17130E() throws IOException;

    /* renamed from: F */
    String mo17131F() throws IOException;

    /* renamed from: G */
    int mo17132G() throws IOException;

    /* renamed from: H */
    String mo17133H() throws IOException;

    @Deprecated
    /* renamed from: I */
    <T> T mo17134I(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException;

    /* renamed from: J */
    <T> T mo17135J(Class<T> cls, C3907o c3907o) throws IOException;

    /* renamed from: K */
    <T> T mo17136K(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException;

    /* renamed from: L */
    <T> void mo17137L(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException;

    @Deprecated
    /* renamed from: M */
    <T> T mo17138M(Class<T> cls, C3907o c3907o) throws IOException;

    /* renamed from: N */
    <K, V> void mo17139N(Map<K, V> map, C3890i0.a<K, V> aVar, C3907o c3907o) throws IOException;

    @Deprecated
    /* renamed from: O */
    <T> void mo17140O(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException;

    /* renamed from: a */
    void mo17141a(List<Long> list) throws IOException;

    /* renamed from: b */
    long mo17142b() throws IOException;

    /* renamed from: c */
    int mo17143c() throws IOException;

    /* renamed from: d */
    int mo17144d() throws IOException;

    /* renamed from: e */
    int mo17145e() throws IOException;

    /* renamed from: f */
    void mo17146f(List<Boolean> list) throws IOException;

    /* renamed from: g */
    AbstractC3886h mo17147g() throws IOException;

    int getTag();

    /* renamed from: h */
    void mo17148h(List<Integer> list) throws IOException;

    /* renamed from: i */
    long mo17149i() throws IOException;

    /* renamed from: j */
    void mo17150j(List<Long> list) throws IOException;

    /* renamed from: k */
    void mo17151k(List<Integer> list) throws IOException;

    /* renamed from: l */
    void mo17152l(List<Integer> list) throws IOException;

    /* renamed from: m */
    int mo17153m() throws IOException;

    /* renamed from: n */
    void mo17154n(List<String> list) throws IOException;

    /* renamed from: o */
    void mo17155o(List<Float> list) throws IOException;

    /* renamed from: p */
    boolean mo17156p() throws IOException;

    /* renamed from: q */
    void mo17157q(List<AbstractC3886h> list) throws IOException;

    /* renamed from: r */
    void mo17158r(List<Double> list) throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    /* renamed from: s */
    long mo17159s() throws IOException;

    /* renamed from: t */
    long mo17160t() throws IOException;

    /* renamed from: u */
    void mo17161u(List<Integer> list) throws IOException;

    /* renamed from: v */
    boolean mo17162v() throws IOException;

    /* renamed from: w */
    void mo17163w(List<Long> list) throws IOException;

    /* renamed from: x */
    void mo17164x(List<Long> list) throws IOException;

    /* renamed from: y */
    void mo17165y(List<Integer> list) throws IOException;

    /* renamed from: z */
    void mo17166z(List<String> list) throws IOException;
}
