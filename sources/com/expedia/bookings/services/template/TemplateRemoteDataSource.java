package com.expedia.bookings.services.template;

import com.expedia.bookings.data.template.Template;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: TemplateRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "", "fetchTemplate", "Lretrofit2/Response;", "Lcom/expedia/bookings/data/template/Template;", "uri", "", "destination", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchExternalTemplate", "templateId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TemplateRemoteDataSource {
    Object fetchExternalTemplate(@NotNull String str, @NotNull Continuation<? super Response<Template>> continuation);

    Object fetchTemplate(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Response<Template>> continuation);
}
