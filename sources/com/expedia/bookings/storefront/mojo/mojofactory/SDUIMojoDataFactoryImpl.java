package com.expedia.bookings.storefront.mojo.mojofactory;

import com.expedia.bookings.storefront.mojo.MojoCustomDeserializer;
import com.expedia.bookings.storefront.mojo.SDUIMojoData;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import ij3.C34830s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIMojoDataFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactoryImpl;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "Lij3/s;", "objectMapper", "Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;", "mojoCustomDeserializer", "<init>", "(Lij3/s;Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;)V", "", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "createMojoData", "(Ljava/lang/String;)Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "Lij3/s;", "Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SDUIMojoDataFactoryImpl implements SDUIMojoDataFactory {
    public static final int $stable = 8;

    @NotNull
    private final MojoCustomDeserializer mojoCustomDeserializer;

    @NotNull
    private final C34830s objectMapper;

    public SDUIMojoDataFactoryImpl(@NotNull C34830s objectMapper, @NotNull MojoCustomDeserializer mojoCustomDeserializer) {
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        Intrinsics.checkNotNullParameter(mojoCustomDeserializer, "mojoCustomDeserializer");
        this.objectMapper = objectMapper;
        this.mojoCustomDeserializer = mojoCustomDeserializer;
    }

    @Override // com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory
    @NotNull
    public SDUIMojoData createMojoData(@NotNull String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Element element = (Element) this.objectMapper.m104110J(Element.class).m104159r("responseKey", response).m104157p(response);
        Intrinsics.m123812g(element);
        return new SDUIMojoData(element, this.mojoCustomDeserializer.getExtractedSheet(response), this.mojoCustomDeserializer.getExtractedStateProperties());
    }
}
