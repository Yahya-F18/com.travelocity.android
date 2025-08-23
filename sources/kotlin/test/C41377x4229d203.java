package kotlin.test;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Assertions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kotlin.test.AssertionsKt__AssertionsKt$assertContains$$inlined$assertArrayContains$AssertionsKt__AssertionsKt$3 */
/* loaded from: classes11.dex */
public final class C41377x4229d203 implements Function0<String> {

    /* renamed from: d */
    public final /* synthetic */ String f164307d;

    /* renamed from: e */
    public final /* synthetic */ Object f164308e;

    /* renamed from: f */
    public final /* synthetic */ Object f164309f;

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(UtilsKt.m130176a(this.f164307d));
        sb4.append("Expected the array to contain the element.\nArray <");
        String string = Arrays.toString((short[]) this.f164308e);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb4.append(string);
        sb4.append(">, element <");
        sb4.append(this.f164309f);
        sb4.append(">.");
        return sb4.toString();
    }
}
