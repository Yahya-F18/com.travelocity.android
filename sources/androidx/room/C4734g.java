package androidx.room;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84124t1;

/* compiled from: CoroutinesRoom.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Landroidx/room/x;", "Lxv3/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/room/x;)Lxv3/k0;", "b", "transactionDispatcher", "room-ktx_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.g */
/* loaded from: classes12.dex */
public final class C4734g {
    @NotNull
    /* renamed from: a */
    public static final AbstractC84087k0 m22728a(@NotNull AbstractC4758x abstractC4758x) {
        Map<String, Object> backingFieldMap = abstractC4758x.getBackingFieldMap();
        Object objM264745a = backingFieldMap.get("QueryDispatcher");
        if (objM264745a == null) {
            objM264745a = C84124t1.m264745a(abstractC4758x.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", objM264745a);
        }
        Intrinsics.m123813h(objM264745a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (AbstractC84087k0) objM264745a;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC84087k0 m22729b(@NotNull AbstractC4758x abstractC4758x) {
        Map<String, Object> backingFieldMap = abstractC4758x.getBackingFieldMap();
        Object objM264745a = backingFieldMap.get("TransactionDispatcher");
        if (objM264745a == null) {
            objM264745a = C84124t1.m264745a(abstractC4758x.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", objM264745a);
        }
        Intrinsics.m123813h(objM264745a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (AbstractC84087k0) objM264745a;
    }
}
