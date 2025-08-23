package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: TripFolderLOBTypeAdapterFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\"\n\b\u0000\u0010\u0007*\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOBTypeAdapterFactory;", "Lcom/google/gson/w;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "T", "Lcom/google/gson/e;", "gson", "Ltp3/a;", "type", "Lcom/google/gson/v;", "create", "(Lcom/google/gson/e;Ltp3/a;)Lcom/google/gson/v;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "TripFolderLOBIsUnknown", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderLOBTypeAdapterFactory implements InterfaceC19445w {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: TripFolderLOBTypeAdapterFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOBTypeAdapterFactory$TripFolderLOBIsUnknown;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TripFolderLOBIsUnknown implements SystemEvent {

        @NotNull
        public static final TripFolderLOBIsUnknown INSTANCE = new TripFolderLOBIsUnknown();

        @NotNull
        private static final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        private TripFolderLOBIsUnknown() {
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public TripFolderLOBTypeAdapterFactory(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(@NotNull C19427e gson, @NotNull C73923a<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!TripFolderLOB.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC19444v<T> abstractC19444vM53913s = gson.m53913s(this, new C73923a<TripFolderLOB>() { // from class: com.expedia.bookings.itin.tripstore.data.TripFolderLOBTypeAdapterFactory$create$delegate$1
        });
        return (AbstractC19444v<T>) new AbstractC19444v<TripFolderLOB>() { // from class: com.expedia.bookings.itin.tripstore.data.TripFolderLOBTypeAdapterFactory.create.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.AbstractC19444v
            public TripFolderLOB read(C76131a reader) throws IOException {
                Intrinsics.checkNotNullParameter(reader, "reader");
                TripFolderLOB tripFolderLOB = abstractC19444vM53913s.read(reader);
                if (tripFolderLOB == null) {
                    SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, TripFolderLOBIsUnknown.INSTANCE, null, null, 6, null);
                }
                return tripFolderLOB == null ? TripFolderLOB.UNKNOWN : tripFolderLOB;
            }

            @Override // com.google.gson.AbstractC19444v
            public void write(C76133c out, TripFolderLOB value) throws IOException {
                Intrinsics.checkNotNullParameter(out, "out");
                abstractC19444vM53913s.write(out, value);
            }
        };
    }
}
