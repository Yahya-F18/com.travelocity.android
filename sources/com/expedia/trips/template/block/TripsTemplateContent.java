package com.expedia.trips.template.block;

import com.expedia.trips.template.block.catalog.TripsTemplateDebugBlock;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateContent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/template/block/TripsTemplateContent;", "", "<init>", "()V", "debugBlock", "Lcom/expedia/trips/template/block/catalog/TripsTemplateDebugBlock;", "getDebugBlock", "()Lcom/expedia/trips/template/block/catalog/TripsTemplateDebugBlock;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
final class TripsTemplateContent {

    @NotNull
    public static final TripsTemplateContent INSTANCE = new TripsTemplateContent();

    @NotNull
    private static final TripsTemplateDebugBlock debugBlock = new TripsTemplateDebugBlock(false, 1, null);

    private TripsTemplateContent() {
    }

    @NotNull
    public final TripsTemplateDebugBlock getDebugBlock() {
        return debugBlock;
    }
}
