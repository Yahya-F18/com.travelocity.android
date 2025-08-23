package p533qb;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p445nb.InterfaceC53905a;
import retrofit2.Retrofit;

/* renamed from: qb.f */
/* loaded from: classes12.dex */
public final class C62176f extends Lambda implements Function0 {

    /* renamed from: d */
    public static final C62176f f247485d = new C62176f();

    public C62176f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value = AbstractC62179i.f247491d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC53905a) ((Retrofit) value).create(InterfaceC53905a.class);
    }
}
