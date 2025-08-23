package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0016J\u0012\u0010.\u001a\u00020,2\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010&R\u001d\u0010(\u001a\u0004\u0018\u00010\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b)\u0010\u001a¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepositoryImpl;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "jsonToItinUtil", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "jsonToFoldersUtil", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "tripSyncManager", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripFolderHelper", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "systemEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "itinErrorId", "", "<init>", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/itin/ItinSource;Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/lang/String;)V", "itinId", "getItinId", "()Ljava/lang/String;", "errorId", "getErrorId", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItin", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itin$delegate", "Lkotlin/Lazy;", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getFolder", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folder$delegate", "folderId", "getFolderId", "folderId$delegate", "fetchFolders", "", "clearFolders", "logFolderIdAvailabilityToTelemetry", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationRepositoryImpl implements ItinConfirmationRepository {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    /* renamed from: folder$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy folder;

    /* renamed from: folderId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy folderId;

    /* renamed from: itin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy itin;
    private final String itinErrorId;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final FolderProvider jsonToFoldersUtil;

    @NotNull
    private final ItinSource jsonToItinUtil;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final SystemEvent systemEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final FindTripFolderHelper tripFolderHelper;

    @NotNull
    private final ITripSyncManager tripSyncManager;

    public ItinConfirmationRepositoryImpl(@NotNull ItinIdentifier itinIdentifier, @NotNull ItinSource jsonToItinUtil, @NotNull FolderProvider jsonToFoldersUtil, @NotNull ITripSyncManager tripSyncManager, @NotNull FindTripFolderHelper tripFolderHelper, @NotNull SystemEventLogger systemEventLogger, @NotNull PageUsableData pageUsableData, @NotNull DateTimeSource dateTimeSource, @NotNull SystemEvent systemEvent, String str) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(jsonToItinUtil, "jsonToItinUtil");
        Intrinsics.checkNotNullParameter(jsonToFoldersUtil, "jsonToFoldersUtil");
        Intrinsics.checkNotNullParameter(tripSyncManager, "tripSyncManager");
        Intrinsics.checkNotNullParameter(tripFolderHelper, "tripFolderHelper");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        this.itinIdentifier = itinIdentifier;
        this.jsonToItinUtil = jsonToItinUtil;
        this.jsonToFoldersUtil = jsonToFoldersUtil;
        this.tripSyncManager = tripSyncManager;
        this.tripFolderHelper = tripFolderHelper;
        this.systemEventLogger = systemEventLogger;
        this.pageUsableData = pageUsableData;
        this.dateTimeSource = dateTimeSource;
        this.systemEvent = systemEvent;
        this.itinErrorId = str;
        this.itin = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.confirmation.utils.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItinConfirmationRepositoryImpl.itin_delegate$lambda$0(this.f48558d);
            }
        });
        this.folder = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.confirmation.utils.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItinConfirmationRepositoryImpl.folder_delegate$lambda$1(this.f48559d);
            }
        });
        this.folderId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.confirmation.utils.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItinConfirmationRepositoryImpl.folderId_delegate$lambda$2(this.f48560d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String folderId_delegate$lambda$2(ItinConfirmationRepositoryImpl itinConfirmationRepositoryImpl) {
        String tripFolderIdFromItinId = itinConfirmationRepositoryImpl.tripFolderHelper.getTripFolderIdFromItinId(itinConfirmationRepositoryImpl.getItinId());
        itinConfirmationRepositoryImpl.logFolderIdAvailabilityToTelemetry(tripFolderIdFromItinId);
        return tripFolderIdFromItinId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripFolder folder_delegate$lambda$1(ItinConfirmationRepositoryImpl itinConfirmationRepositoryImpl) {
        return itinConfirmationRepositoryImpl.jsonToFoldersUtil.getTripFolderDetails(itinConfirmationRepositoryImpl.getItinId());
    }

    private final String getItinId() {
        return this.itinIdentifier.getItinId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Itin itin_delegate$lambda$0(ItinConfirmationRepositoryImpl itinConfirmationRepositoryImpl) {
        return itinConfirmationRepositoryImpl.jsonToItinUtil.getItin(itinConfirmationRepositoryImpl.getItinId());
    }

    private final void logFolderIdAvailabilityToTelemetry(String folderId) {
        this.pageUsableData.markAllViewsLoaded(this.dateTimeSource.now().getMillis());
        String str = (folderId == null || folderId.length() == 0) ? "0" : "1";
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        SystemEvent systemEvent = this.systemEvent;
        Pair pairM122991a = TuplesKt.m122991a("hasTripFolderId", str);
        String loadTimeInSeconds = this.pageUsableData.getLoadTimeInSeconds();
        if (loadTimeInSeconds == null) {
            loadTimeInSeconds = "";
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, systemEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("measurement", loadTimeInSeconds)), null, 4, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    public void clearFolders() {
        this.tripSyncManager.clearTripFolders();
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    public void fetchFolders() {
        this.pageUsableData.markPageLoadStarted(this.dateTimeSource.now().getMillis());
        this.tripSyncManager.fetchTripFoldersFromApi(true);
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    /* renamed from: getErrorId, reason: from getter */
    public String getItinErrorId() {
        return this.itinErrorId;
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    public TripFolder getFolder() {
        return (TripFolder) this.folder.getValue();
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    public String getFolderId() {
        return (String) this.folderId.getValue();
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository
    public Itin getItin() {
        return (Itin) this.itin.getValue();
    }
}
