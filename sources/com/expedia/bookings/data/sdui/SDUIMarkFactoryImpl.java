package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.SDUIUri;
import ke.HttpURI;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIMarkFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIMarkFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIMarkFactory;", "<init>", "()V", "Lke/n2;", "mark", "Lcom/expedia/bookings/data/sdui/SDUIMark;", "create", "(Lke/n2;)Lcom/expedia/bookings/data/sdui/SDUIMark;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIMarkFactoryImpl implements SDUIMarkFactory {
    @Override // com.expedia.bookings.data.sdui.SDUIMarkFactory
    @NotNull
    public SDUIMark create(@NotNull Mark mark) {
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(mark, "mark");
        Mark.Url url = mark.getUrl();
        return new SDUIMark(mark.getDescription(), mark.getToken(), (url == null || (httpURI = url.getHttpURI()) == null) ? null : new SDUIUri.Http(httpURI.getValue(), httpURI.getRelativePath()));
    }
}
