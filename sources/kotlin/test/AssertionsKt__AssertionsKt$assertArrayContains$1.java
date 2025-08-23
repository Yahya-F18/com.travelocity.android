package kotlin.test;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: Assertions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AssertionsKt__AssertionsKt$assertArrayContains$1 implements Function0<String> {

    /* renamed from: d */
    public final /* synthetic */ String f164334d;

    /* renamed from: e */
    public final /* synthetic */ Function1<Object, String> f164335e;

    /* renamed from: f */
    public final /* synthetic */ Object f164336f;

    /* renamed from: g */
    public final /* synthetic */ Object f164337g;

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return UtilsKt.m130176a(this.f164334d) + "Expected the array to contain the element.\nArray <" + this.f164335e.invoke(this.f164336f) + ">, element <" + this.f164337g + ">.";
    }
}
