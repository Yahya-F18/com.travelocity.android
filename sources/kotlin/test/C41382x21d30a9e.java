package kotlin.test;

import bu3.C7027b;
import kotlin.Metadata;
import kotlin.UIntArray;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Assertions.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kotlin.test.AssertionsKt__AssertionsKt$assertContains-C3Mhb4g$$inlined$assertArrayContains$AssertionsKt__AssertionsKt$1 */
/* loaded from: classes11.dex */
public final class C41382x21d30a9e implements Function0<String> {

    /* renamed from: d */
    public final /* synthetic */ String f164322d;

    /* renamed from: e */
    public final /* synthetic */ Object f164323e;

    /* renamed from: f */
    public final /* synthetic */ Object f164324f;

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return UtilsKt.m130176a(this.f164322d) + "Expected the array to contain the element.\nArray <" + C7027b.m30040b(((UIntArray) this.f164323e).getCom.google.android.libraries.places.api.model.PlaceTypes.STORAGE java.lang.String()) + ">, element <" + this.f164324f + ">.";
    }
}
