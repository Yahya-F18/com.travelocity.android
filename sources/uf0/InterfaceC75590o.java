package uf0;

import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.InterfaceC27077b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;

/* compiled from: Storage.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H'¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH'¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luf0/o;", "", "Lcf0/a;", "datadogContext", "", "forceNewBatch", "Lkotlin/Function1;", "Lff0/b;", "", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/a;ZLkotlin/jvm/functions/Function1;)V", "Luf0/d;", "d", "()Luf0/d;", "Luf0/e;", "batchId", "Lrf0/g;", "removalReason", "deleteBatch", "b", "(Luf0/e;Lrf0/g;Z)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.o */
/* loaded from: classes17.dex */
public interface InterfaceC75590o {
    /* renamed from: b */
    void mo236840b(@NotNull BatchId batchId, @NotNull AbstractC65347g removalReason, boolean deleteBatch);

    /* renamed from: c */
    void mo236841c(@NotNull DatadogContext datadogContext, boolean forceNewBatch, @NotNull Function1<? super InterfaceC27077b, Unit> callback);

    /* renamed from: d */
    BatchData mo236842d();
}
