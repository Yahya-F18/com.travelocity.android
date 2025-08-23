package com.expedia.bookings.services.template;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateRepo.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010JP\u0010\u0019\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateRepo;", "", "", "uri", "destination", "expUserId", "", "isOffline", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "load", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Law3/i;", "templateId", "forceFetch", "loadExternal", "(Ljava/lang/String;Ljava/lang/String;Z)Law3/i;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "template", "shouldRefresh", "Lkotlin/Function0;", "", "onSuccess", "refreshExternal", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "fetch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TemplateRepo {

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC5604i load$default(TemplateRepo templateRepo, String str, String str2, String str3, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            return templateRepo.load(str, str2, str3, z14);
        }
    }

    Object fetch(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Template> continuation);

    @NotNull
    InterfaceC5604i<EGResult<Template>> load(@NotNull String uri, @NotNull String destination, @NotNull String expUserId, boolean isOffline);

    @NotNull
    InterfaceC5604i<EGResult<Template>> loadExternal(@NotNull String templateId, @NotNull String expUserId, boolean forceFetch);

    void refreshExternal(@NotNull String templateId, @NotNull String expUserId, @NotNull Function1<? super Template, Boolean> shouldRefresh, @NotNull Function0<Unit> onSuccess);
}
