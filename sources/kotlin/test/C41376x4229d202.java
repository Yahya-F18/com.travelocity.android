package kotlin.test;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Assertions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kotlin.test.AssertionsKt__AssertionsKt$assertContains$$inlined$assertArrayContains$AssertionsKt__AssertionsKt$2 */
/* loaded from: classes11.dex */
public final class C41376x4229d202 implements Function0<String> {

    /* renamed from: d */
    public final /* synthetic */ String f164304d;

    /* renamed from: e */
    public final /* synthetic */ Object f164305e;

    /* renamed from: f */
    public final /* synthetic */ Object f164306f;

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(UtilsKt.m130176a(this.f164304d));
        sb4.append("Expected the array to contain the element.\nArray <");
        String string = Arrays.toString((byte[]) this.f164305e);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb4.append(string);
        sb4.append(">, element <");
        sb4.append(this.f164306f);
        sb4.append(">.");
        return sb4.toString();
    }
}
