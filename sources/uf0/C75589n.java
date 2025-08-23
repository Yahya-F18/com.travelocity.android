package uf0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.InterfaceC27077b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;

/* compiled from: NoOpStorage.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luf0/n;", "Luf0/o;", "<init>", "()V", "Lcf0/a;", "datadogContext", "", "forceNewBatch", "Lkotlin/Function1;", "Lff0/b;", "", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/a;ZLkotlin/jvm/functions/Function1;)V", "Luf0/d;", "d", "()Luf0/d;", "Luf0/e;", "batchId", "Lrf0/g;", "removalReason", "deleteBatch", "b", "(Luf0/e;Lrf0/g;Z)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.n */
/* loaded from: classes17.dex */
public final class C75589n implements InterfaceC75590o {
    @Override // uf0.InterfaceC75590o
    /* renamed from: b */
    public void mo236840b(@NotNull BatchId batchId, @NotNull AbstractC65347g removalReason, boolean deleteBatch) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        Intrinsics.checkNotNullParameter(removalReason, "removalReason");
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: c */
    public void mo236841c(@NotNull DatadogContext datadogContext, boolean forceNewBatch, @NotNull Function1<? super InterfaceC27077b, Unit> callback) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: d */
    public BatchData mo236842d() {
        return null;
    }
}
