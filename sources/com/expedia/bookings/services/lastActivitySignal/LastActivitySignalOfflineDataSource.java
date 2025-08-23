package com.expedia.bookings.services.lastActivitySignal;

import aw3.InterfaceC5604i;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LastActivitySignalOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSource;", "", "", "", Element.JSON_PROPERTY_KEY, "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "data", "", "save", "(Ljava/util/List;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "load", "(Ljava/util/List;)Law3/i;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LastActivitySignalOfflineDataSource {
    Object clearAll(@NotNull Continuation<? super Unit> continuation);

    Object delete(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<LastActivitySignalDataModel> load(@NotNull List<String> key);

    Object save(@NotNull List<String> list, @NotNull LastActivitySignalDataModel lastActivitySignalDataModel, @NotNull Continuation<? super Unit> continuation);
}
