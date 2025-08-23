package com.expedia.bookings.services.template;

import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateContextProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: TemplateRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "templateApi", "Lcom/expedia/bookings/services/template/TemplateApi;", "templateContextProvider", "Lcom/expedia/bookings/data/template/TemplateContextProvider;", "<init>", "(Lcom/expedia/bookings/services/template/TemplateApi;Lcom/expedia/bookings/data/template/TemplateContextProvider;)V", "fetchTemplate", "Lretrofit2/Response;", "Lcom/expedia/bookings/data/template/Template;", "uri", "", "destination", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchExternalTemplate", "templateId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TemplateRemoteDataSourceImpl implements TemplateRemoteDataSource {

    @NotNull
    private final TemplateApi templateApi;

    @NotNull
    private final TemplateContextProvider templateContextProvider;

    public TemplateRemoteDataSourceImpl(@NotNull TemplateApi templateApi, @NotNull TemplateContextProvider templateContextProvider) {
        Intrinsics.checkNotNullParameter(templateApi, "templateApi");
        Intrinsics.checkNotNullParameter(templateContextProvider, "templateContextProvider");
        this.templateApi = templateApi;
        this.templateContextProvider = templateContextProvider;
    }

    @Override // com.expedia.bookings.services.template.TemplateRemoteDataSource
    public Object fetchExternalTemplate(@NotNull String str, @NotNull Continuation<? super Response<Template>> continuation) {
        return this.templateApi.fetchExternal(str, continuation);
    }

    @Override // com.expedia.bookings.services.template.TemplateRemoteDataSource
    public Object fetchTemplate(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Response<Template>> continuation) {
        return this.templateApi.fetchTemplate(this.templateContextProvider.templateContext(str, str2), continuation);
    }
}
