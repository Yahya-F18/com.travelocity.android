package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.apollographql.fragment.Illustration;
import com.expedia.bookings.data.sdui.element.SDUIillustration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIillustrationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIillustrationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUIillustrationFactory;", "<init>", "()V", "getSDUIillustration", "Lcom/expedia/bookings/data/sdui/element/SDUIillustration;", "illustration", "Lcom/expedia/bookings/apollographql/fragment/Illustration;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIillustrationFactoryImpl implements SDUIillustrationFactory {
    @Override // com.expedia.bookings.data.sdui.factory.SDUIillustrationFactory
    @NotNull
    public SDUIillustration getSDUIillustration(@NotNull Illustration illustration) {
        Intrinsics.checkNotNullParameter(illustration, "illustration");
        return new SDUIillustration(illustration.getUrl(), illustration.getDescription(), illustration.getId());
    }
}
