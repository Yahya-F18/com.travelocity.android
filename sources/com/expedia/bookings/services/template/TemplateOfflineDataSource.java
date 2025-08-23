package com.expedia.bookings.services.template;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.template.Template;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateOfflineDataSource;", "", "", "uri", "destination", "expUserId", "Law3/i;", "Lcom/expedia/bookings/data/template/Template;", "loadTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/template/Template;", "template", "", "saveTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/template/Template;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TemplateOfflineDataSource {
    Template fetchTemplate(@NotNull String uri, @NotNull String destination, @NotNull String expUserId);

    @NotNull
    InterfaceC5604i<Template> loadTemplate(@NotNull String uri, @NotNull String destination, @NotNull String expUserId);

    Object saveTemplate(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Template template, @NotNull Continuation<? super Unit> continuation);
}
