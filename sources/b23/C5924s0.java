package b23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e23.AbstractC23885a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULAction.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lb23/s0;", "Lb23/q0;", "", "siteKey", "Lkotlin/Function1;", "", "onSuccess", "Le23/a;", "onFailure", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.s0 */
/* loaded from: classes3.dex */
public final class C5924s0 extends AbstractC5920q0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String siteKey;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> onSuccess;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC23885a, Unit> onFailure;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5924s0(@NotNull String siteKey, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super AbstractC23885a, Unit> onFailure) {
        super(null);
        Intrinsics.checkNotNullParameter(siteKey, "siteKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.siteKey = siteKey;
        this.onSuccess = onSuccess;
        this.onFailure = onFailure;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<AbstractC23885a, Unit> m26546a() {
        return this.onFailure;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<String, Unit> m26547b() {
        return this.onSuccess;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSiteKey() {
        return this.siteKey;
    }
}
