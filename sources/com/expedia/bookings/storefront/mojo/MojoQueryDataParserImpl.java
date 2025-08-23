package com.expedia.bookings.storefront.mojo;

import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p550qs.MojoSectionQuery;

/* compiled from: MojoQueryDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParserImpl;", "Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParser;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "mojoFactory", "<init>", "(Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;)V", "Lqs/b$b;", "data", "Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "parse", "(Lqs/b$b;)Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MojoQueryDataParserImpl implements MojoQueryDataParser {
    public static final int $stable = 8;

    @NotNull
    private final SDUIMojoDataFactory mojoFactory;

    public MojoQueryDataParserImpl(@NotNull SDUIMojoDataFactory mojoFactory) {
        Intrinsics.checkNotNullParameter(mojoFactory, "mojoFactory");
        this.mojoFactory = mojoFactory;
    }

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public SDUIMojoData parse(@NotNull MojoSectionQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SDUIMojoDataFactory sDUIMojoDataFactory = this.mojoFactory;
        MojoSectionQuery.MojoSection mojoSection = data.getMojoSection();
        return sDUIMojoDataFactory.createMojoData(String.valueOf(mojoSection != null ? mojoSection.getData() : null));
    }
}
