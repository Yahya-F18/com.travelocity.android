package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.itin.FetchTripSource;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.itin.tripstore.TripsStorageManager;
import com.expedia.bookings.itin.tripstore.data.AddTripError;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderAddResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolderAddResponseData;
import com.expedia.bookings.itin.tripstore.data.TripFolderAddResult;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.tripstore.data.TripFolderServiceErrorResponse;
import com.expedia.bookings.itin.tripstore.data.TripFoldersSyncResult;
import com.expedia.bookings.itin.tripstore.data.TripSyncError;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.TripFolderService;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.ReadableInstant;
import org.json.JSONObject;
import vs3.C78305b;
import vt3.C78332b;
import vt3.C78333c;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: TripSyncManager.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020+2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J'\u00106\u001a\u0002002\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020 H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002002\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000200H\u0016¢\u0006\u0004\b;\u00102J\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020\"0<H\u0007¢\u0006\u0004\b=\u0010>J-\u0010A\u001a\u0002002\u0006\u0010!\u001a\u00020 2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020$0?2\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010BJ%\u0010A\u001a\b\u0012\u0004\u0012\u00020$0C2\u0006\u0010!\u001a\u00020 2\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010DJ%\u0010F\u001a\u0002002\u0006\u0010!\u001a\u00020 2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020$0EH\u0016¢\u0006\u0004\bF\u0010GJ-\u0010J\u001a\u0002002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020(0EH\u0016¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u0002002\u0006\u0010L\u001a\u00020 2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020(0EH\u0016¢\u0006\u0004\bM\u0010GJ\u000f\u0010N\u001a\u000200H\u0016¢\u0006\u0004\bN\u00102J#\u0010R\u001a\u0002002\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u00108\u001a\u00020+¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\b\u0012\u0004\u0012\u00020P0O2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020P0O¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010_R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010cR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010dR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010eR\u0014\u0010f\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010jR\u0014\u0010l\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR,\u0010p\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020+0n0m8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006{"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripSyncManager;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "jsonToFolderUtil", "Lcom/expedia/bookings/services/TripFolderService;", "tripFolderService", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "tripSyncStateModel", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "networkUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "tripFoldersLastUpdatedTimeUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;", "networkThreadPoolFactory", "computeAndStorageThreadPoolFactory", "guestAndSharedThreadPoolFactory", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTime", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "tripFolderFilterUtil", "Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "storageManager", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;Lcom/expedia/bookings/services/TripFolderService;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;Lcom/google/gson/e;)V", "", "tripFolderId", "Lorg/json/JSONObject;", "folderJSON", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "mapFolderDetailsToSyncResultAndStoreTripDetails", "(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "addFolderResponseJSON", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "mapFolderDetailsToAddResultAndStoreTripDetails", "(Lorg/json/JSONObject;)Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "", "wasTripFoldersUpdatedInLastFiveMins", "()Z", "wasTripFolderUpdatedInLastFiveMins", "(Ljava/lang/String;)Z", "", "stopOngoingBackgroundSyncTasks", "()V", "apiCall", "status", "info", "logToTelemetry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "forceRefresh", "fetchTripFoldersFromApi", "(Z)V", "fetchTripFoldersFromLocalStorage", "Lws3/q;", "fetchEmptyFolderDetails", "()Lws3/q;", "Lws3/x;", "observer", "fetchTripFolderDetailsFromApi", "(Ljava/lang/String;Lws3/x;Z)V", "Lws3/z;", "(Ljava/lang/String;Z)Lws3/z;", "Lio/reactivex/rxjava3/observers/c;", "fetchTripFolderDetailsFromLocalStorage", "(Ljava/lang/String;Lio/reactivex/rxjava3/observers/c;)V", "email", "itineraryNumber", "addGuestBookedItinerary", "(Ljava/lang/String;Ljava/lang/String;Lio/reactivex/rxjava3/observers/c;)V", "shareUrl", "addSharedItinerary", "clearTripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folders", "fetchTripFolderDetailsFromApiInBackground", "(Ljava/util/List;Z)V", "allFolders", "getFoldersToBeUpdated", "(Ljava/util/List;)Ljava/util/List;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lcom/expedia/bookings/services/TripFolderService;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "getTripSyncStateModel", "()Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFoldersLastUpdatedTimeUtil;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/utils/DateTimeSource;", "getDateTime", "()Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "Lcom/expedia/bookings/itin/tripstore/TripsStorageManager;", "Lcom/google/gson/e;", "LOGGING_TAG", "Ljava/lang/String;", "Lws3/y;", "networkScheduler", "Lws3/y;", "computeAndStorageScheduler", "guestAndSharedScheduler", "Lvt3/b;", "Lkotlin/Pair;", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult;", "tripFoldersSyncResultPairSubject", "Lvt3/b;", "getTripFoldersSyncResultPairSubject", "()Lvt3/b;", "Lxs3/b;", "activeTasksDisposable", "Lxs3/b;", "getActiveTasksDisposable", "()Lxs3/b;", "setActiveTasksDisposable", "(Lxs3/b;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripSyncManager implements ITripSyncManager {
    public static final int $stable = 8;

    @NotNull
    private final String LOGGING_TAG;

    @NotNull
    private volatile C83961b activeTasksDisposable;

    @NotNull
    private final AbstractC80857y computeAndStorageScheduler;

    @NotNull
    private final DateTimeSource dateTime;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final AbstractC80857y guestAndSharedScheduler;

    @NotNull
    private final FolderProvider jsonToFolderUtil;

    @NotNull
    private final AbstractC80857y networkScheduler;

    @NotNull
    private final NetworkUtil networkUtil;

    @NotNull
    private final TripsStorageManager storageManager;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TripFolderFilterUtil tripFolderFilterUtil;

    @NotNull
    private final TripFolderService tripFolderService;

    @NotNull
    private final TripFoldersLastUpdatedTimeUtil tripFoldersLastUpdatedTimeUtil;

    @NotNull
    private final C78332b<Pair<TripFoldersSyncResult, Boolean>> tripFoldersSyncResultPairSubject;

    @NotNull
    private final TripSyncStateModel tripSyncStateModel;

    @NotNull
    private final UserState userState;

    public TripSyncManager(@NotNull FolderProvider jsonToFolderUtil, @NotNull TripFolderService tripFolderService, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserState userState, @NotNull TripSyncStateModel tripSyncStateModel, @NotNull NetworkUtil networkUtil, @NotNull TripFoldersLastUpdatedTimeUtil tripFoldersLastUpdatedTimeUtil, @NotNull TripFixedThreadPoolSchedulerFactory networkThreadPoolFactory, @NotNull TripFixedThreadPoolSchedulerFactory computeAndStorageThreadPoolFactory, @NotNull TripFixedThreadPoolSchedulerFactory guestAndSharedThreadPoolFactory, @NotNull SystemEventLogger systemEventLogger, @NotNull DateTimeSource dateTime, @NotNull TripFolderFilterUtil tripFolderFilterUtil, @NotNull TripsStorageManager storageManager, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(jsonToFolderUtil, "jsonToFolderUtil");
        Intrinsics.checkNotNullParameter(tripFolderService, "tripFolderService");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tripSyncStateModel, "tripSyncStateModel");
        Intrinsics.checkNotNullParameter(networkUtil, "networkUtil");
        Intrinsics.checkNotNullParameter(tripFoldersLastUpdatedTimeUtil, "tripFoldersLastUpdatedTimeUtil");
        Intrinsics.checkNotNullParameter(networkThreadPoolFactory, "networkThreadPoolFactory");
        Intrinsics.checkNotNullParameter(computeAndStorageThreadPoolFactory, "computeAndStorageThreadPoolFactory");
        Intrinsics.checkNotNullParameter(guestAndSharedThreadPoolFactory, "guestAndSharedThreadPoolFactory");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(tripFolderFilterUtil, "tripFolderFilterUtil");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.jsonToFolderUtil = jsonToFolderUtil;
        this.tripFolderService = tripFolderService;
        this.userState = userState;
        this.tripSyncStateModel = tripSyncStateModel;
        this.networkUtil = networkUtil;
        this.tripFoldersLastUpdatedTimeUtil = tripFoldersLastUpdatedTimeUtil;
        this.systemEventLogger = systemEventLogger;
        this.dateTime = dateTime;
        this.tripFolderFilterUtil = tripFolderFilterUtil;
        this.storageManager = storageManager;
        this.gson = gson;
        this.LOGGING_TAG = "TRIP_SYNC_LOG";
        this.networkScheduler = networkThreadPoolFactory.getScheduler();
        this.computeAndStorageScheduler = computeAndStorageThreadPoolFactory.getScheduler();
        this.guestAndSharedScheduler = guestAndSharedThreadPoolFactory.getScheduler();
        C78332b<Pair<TripFoldersSyncResult, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.tripFoldersSyncResultPairSubject = c78332bM246056c;
        this.activeTasksDisposable = new C83961b();
        userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isLoggedIn) {
                Intrinsics.checkNotNullParameter(isLoggedIn, "isLoggedIn");
                if (isLoggedIn.booleanValue()) {
                    FetchTripSource.DefaultImpls.fetchTripFoldersFromApi$default(TripSyncManager.this, false, 1, null);
                } else {
                    TripSyncManager.this.clearTripFolders();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logToTelemetry(String apiCall, String status, String info) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new TripSyncManagerSystemEvent(), C41077t.m123594n(TuplesKt.m122991a("apiCall", apiCall), TuplesKt.m122991a("status", status), TuplesKt.m122991a("info", info)), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripFolderAddResult mapFolderDetailsToAddResultAndStoreTripDetails(JSONObject addFolderResponseJSON) {
        TripFolderAddResponse tripFolderAddResponse = (TripFolderAddResponse) this.gson.m53906l(addFolderResponseJSON.toString(), TripFolderAddResponse.class);
        TripFolderAddResponseData data = tripFolderAddResponse.getData();
        List<TripFolderServiceErrorResponse> errors = tripFolderAddResponse.getErrors();
        if (data != null) {
            TripFolder tripFolder = data.getTripFolder();
            tripFolder.setLastUpdatedTime(this.dateTime.now());
            this.storageManager.writeAndAddToRepo(tripFolder.getTripFolderId(), tripFolder);
            this.storageManager.storeTripDetailsToLocalStorage(tripFolder.getTripDetails());
            Log.m40552d(this.LOGGING_TAG, "mapFolderDetailsToAddResultAndStoreTripDetails() - add guest/shared itinerary api call success for trip folder id " + tripFolder.getTripFolderId());
            return new TripFolderAddResult.Success(data);
        }
        if (errors != null) {
            TripFolderServiceErrorResponse tripFolderServiceErrorResponse = (TripFolderServiceErrorResponse) CollectionsKt.firstOrNull(errors);
            logToTelemetry("addGuestOrShared", "ERROR", "errorCode:" + (tripFolderServiceErrorResponse != null ? tripFolderServiceErrorResponse.getErrorCode() : null));
            if (tripFolderServiceErrorResponse != null && Intrinsics.m123810e(tripFolderServiceErrorResponse.getErrorCode(), "USER_NOT_AUTHENTICATED")) {
                Log.m40552d(this.LOGGING_TAG, "mapFolderDetailsToAddResultAndStoreTripDetails() - add guest/shared itinerary api call failure, authentication error");
                return new TripFolderAddResult.Error(AddTripError.AUTHENTICATION_ERROR);
            }
        }
        return new TripFolderAddResult.Error(AddTripError.FAILED_TO_ADD_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripFolderDetailsSyncResult mapFolderDetailsToSyncResultAndStoreTripDetails(String tripFolderId, JSONObject folderJSON) {
        TripFolderDetailsResponse tripFolderDetailsResponse = (TripFolderDetailsResponse) this.gson.m53906l(folderJSON.toString(), TripFolderDetailsResponse.class);
        TripFolder data = tripFolderDetailsResponse.getData();
        List<TripFolderServiceErrorResponse> errors = tripFolderDetailsResponse.getErrors();
        if (data != null) {
            data.setLastUpdatedTime(this.dateTime.now());
            this.storageManager.writeAndAddToRepo(tripFolderId, data);
            this.storageManager.storeTripDetailsToLocalStorage(data.getTripDetails());
            this.tripSyncStateModel.getTripFolderDetailsFetched().onNext(data);
            Log.m40552d(this.LOGGING_TAG, "mapFolderDetailsToSyncResultAndStoreTripDetails() - tripfolder details api call success for trip folder id " + data.getTripFolderId());
            return new TripFolderDetailsSyncResult.Success(data);
        }
        if (errors != null) {
            TripFolderServiceErrorResponse tripFolderServiceErrorResponse = (TripFolderServiceErrorResponse) CollectionsKt.firstOrNull(errors);
            logToTelemetry("tripFolderDetails", "ERROR", "errorCode:" + (tripFolderServiceErrorResponse != null ? tripFolderServiceErrorResponse.getErrorCode() : null) + ", tripFolderId:" + tripFolderId);
            if (tripFolderServiceErrorResponse != null && Intrinsics.m123810e(tripFolderServiceErrorResponse.getErrorCode(), "USER_NOT_AUTHENTICATED")) {
                Log.m40552d(this.LOGGING_TAG, "mapFolderDetailsToSyncResultAndStoreTripDetails() - tripfolder details api call failure, authentication error");
                return new TripFolderDetailsSyncResult.Error(TripSyncError.AUTHENTICATION_ERROR);
            }
        }
        Log.m40552d(this.LOGGING_TAG, "mapFolderDetailsToSyncResultAndStoreTripDetails() - tripfolder details api call failure, unknown error");
        return new TripFolderDetailsSyncResult.Error(TripSyncError.UNKNOWN_ERROR);
    }

    private final void stopOngoingBackgroundSyncTasks() {
        Log.m40552d(this.LOGGING_TAG, "stopOngoingBackgroundSyncTasks() - stopping ongoing background sync tasks, number of active tasks = " + this.activeTasksDisposable.m264284g());
        this.activeTasksDisposable.m264282e();
    }

    private final boolean wasTripFolderUpdatedInLastFiveMins(String tripFolderId) {
        DateTime lastUpdatedTime;
        TripFolder tripFolderDetails = this.jsonToFolderUtil.getTripFolderDetails(tripFolderId);
        return (tripFolderDetails == null || (lastUpdatedTime = tripFolderDetails.getLastUpdatedTime()) == null || lastUpdatedTime.compareTo((ReadableInstant) this.dateTime.now().minusMinutes(5)) <= 0) ? false : true;
    }

    private final boolean wasTripFoldersUpdatedInLastFiveMins() {
        return this.tripFoldersLastUpdatedTimeUtil.fetchTripFoldersTimeStampFromStorage().compareTo((ReadableInstant) this.dateTime.now().minusMinutes(5)) > 0;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void addGuestBookedItinerary(@NotNull String email, @NotNull String itineraryNumber, @NotNull final AbstractC35179c<TripFolderAddResult> observer) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.networkUtil.isOnline()) {
            Log.m40552d(this.LOGGING_TAG, "addGuestBookedItinerary() - add guest booked itinerary api call error NO_NETWORK, ending add");
            observer.onNext(new TripFolderAddResult.Error(AddTripError.NO_NETWORK));
            observer.onComplete();
        } else if (this.userState.isUserAuthenticated()) {
            Log.m40552d(this.LOGGING_TAG, "addGuestBookedItinerary() - ensuring user account is refreshed, starting add guest booked itinerary api call");
            Intrinsics.m123812g(this.tripFolderService.addGuestBookedItinerary(email, itineraryNumber, this.guestAndSharedScheduler).observeOn(this.guestAndSharedScheduler).map(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addGuestBookedItinerary.1
                @Override // zs3.InterfaceC88525o
                public final TripFolderAddResult apply(JSONObject addResponseJSON) {
                    Intrinsics.checkNotNullParameter(addResponseJSON, "addResponseJSON");
                    return TripSyncManager.this.mapFolderDetailsToAddResultAndStoreTripDetails(addResponseJSON);
                }
            }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addGuestBookedItinerary.2
                @Override // zs3.InterfaceC88517g
                public final void accept(TripFolderAddResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    observer.onNext(it);
                }
            }, new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addGuestBookedItinerary.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TripSyncManager.this.logToTelemetry("addGuestOrShared", "ERROR", "errorMessage:" + it.getLocalizedMessage());
                    observer.onNext(new TripFolderAddResult.Error(((it instanceof TimeoutException) || (it instanceof SocketTimeoutException)) ? AddTripError.NO_NETWORK : AddTripError.FAILED_TO_ADD_ERROR));
                    observer.onComplete();
                }
            }, new InterfaceC88511a() { // from class: com.expedia.bookings.itin.tripstore.utils.d
                @Override // zs3.InterfaceC88511a
                public final void run() {
                    observer.onComplete();
                }
            }));
        } else {
            Log.m40552d(this.LOGGING_TAG, "addGuestBookedItinerary() - user not authenticated, ending add");
            observer.onNext(new TripFolderAddResult.Error(AddTripError.AUTHENTICATION_ERROR));
            observer.onComplete();
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void addSharedItinerary(@NotNull String shareUrl, @NotNull final AbstractC35179c<TripFolderAddResult> observer) {
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.networkUtil.isOnline()) {
            Log.m40552d(this.LOGGING_TAG, "addSharedItinerary() - add shared itinerary api call error NO_NETWORK, ending add");
            observer.onNext(new TripFolderAddResult.Error(AddTripError.NO_NETWORK));
            observer.onComplete();
        } else if (this.userState.isUserAuthenticated()) {
            Log.m40552d(this.LOGGING_TAG, "addSharedItinerary() - ensuring user account is refreshed, starting add shared itinerary api call");
            Intrinsics.m123812g(this.tripFolderService.addSharedItineraryProducts(shareUrl, this.guestAndSharedScheduler).observeOn(this.guestAndSharedScheduler).map(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addSharedItinerary.1
                @Override // zs3.InterfaceC88525o
                public final TripFolderAddResult apply(JSONObject addResponseJSON) {
                    Intrinsics.checkNotNullParameter(addResponseJSON, "addResponseJSON");
                    return TripSyncManager.this.mapFolderDetailsToAddResultAndStoreTripDetails(addResponseJSON);
                }
            }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addSharedItinerary.2
                @Override // zs3.InterfaceC88517g
                public final void accept(TripFolderAddResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    observer.onNext(it);
                }
            }, new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.addSharedItinerary.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TripSyncManager.this.logToTelemetry("addGuestOrShared", "ERROR", "errorMessage:" + it.getLocalizedMessage());
                    observer.onNext(new TripFolderAddResult.Error(((it instanceof TimeoutException) || (it instanceof SocketTimeoutException)) ? AddTripError.NO_NETWORK : AddTripError.FAILED_TO_ADD_ERROR));
                    observer.onComplete();
                }
            }, new InterfaceC88511a() { // from class: com.expedia.bookings.itin.tripstore.utils.c
                @Override // zs3.InterfaceC88511a
                public final void run() {
                    observer.onComplete();
                }
            }));
        } else {
            Log.m40552d(this.LOGGING_TAG, "addSharedItinerary() - user not authenticated, ending add");
            observer.onNext(new TripFolderAddResult.Error(AddTripError.AUTHENTICATION_ERROR));
            observer.onComplete();
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void clearTripFolders() {
        Log.m40552d(this.LOGGING_TAG, "clearTripFolders() - User signed out/private data cleared - stopping tasks and clearing trip folders from storage");
        stopOngoingBackgroundSyncTasks();
        this.storageManager.clearStorage();
        this.tripFoldersLastUpdatedTimeUtil.clearTimeStampInStorage();
        this.tripSyncStateModel.getTripFoldersOnDiskChanged().onNext(Unit.f159932a);
    }

    @NotNull
    public final AbstractC80849q<JSONObject> fetchEmptyFolderDetails() {
        AbstractC80849q<JSONObject> abstractC80849qEmpty = AbstractC80849q.empty();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
        return abstractC80849qEmpty;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void fetchTripFolderDetailsFromApi(@NotNull final String tripFolderId, @NotNull final InterfaceC80856x<TripFolderDetailsSyncResult> observer, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.networkUtil.isOnline()) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromApi() - tripfolder details api call error NO_NETWORK, ending fetch");
            observer.onNext(new TripFolderDetailsSyncResult.Error(TripSyncError.NO_NETWORK));
            observer.onComplete();
        } else if (!this.userState.isUserAuthenticated()) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromApi() - user not authenticated, ending fetch");
            observer.onNext(new TripFolderDetailsSyncResult.Error(TripSyncError.AUTHENTICATION_ERROR));
            observer.onComplete();
        } else if (forceRefresh || !wasTripFolderUpdatedInLastFiveMins(tripFolderId)) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromApi() - ensuring user account is refreshed, starting fetch trip folder details api call");
            Intrinsics.m123812g(fetchEmptyFolderDetails().observeOn(this.computeAndStorageScheduler).map(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApi.1
                @Override // zs3.InterfaceC88525o
                public final TripFolderDetailsSyncResult apply(JSONObject folderJSON) {
                    Intrinsics.checkNotNullParameter(folderJSON, "folderJSON");
                    return TripSyncManager.this.mapFolderDetailsToSyncResultAndStoreTripDetails(tripFolderId, folderJSON);
                }
            }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApi.2
                @Override // zs3.InterfaceC88517g
                public final void accept(TripFolderDetailsSyncResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    observer.onNext(it);
                }
            }, new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApi.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TripSyncManager.this.logToTelemetry("tripFolderDetails", "ERROR", "errorMessage:" + it.getLocalizedMessage() + ", tripFolderId:" + tripFolderId);
                    observer.onNext(new TripFolderDetailsSyncResult.Error(TripSyncError.UNKNOWN_ERROR));
                    observer.onComplete();
                }
            }, new InterfaceC88511a() { // from class: com.expedia.bookings.itin.tripstore.utils.b
                @Override // zs3.InterfaceC88511a
                public final void run() {
                    observer.onComplete();
                }
            }));
        } else {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromApi() - tripfolder details was updated in the last 5 mins, ending fetch");
            observer.onComplete();
        }
    }

    public final void fetchTripFolderDetailsFromApiInBackground(@NotNull List<TripFolder> folders, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        this.activeTasksDisposable.mo25118a(AbstractC80849q.fromArray(folders).subscribeOn(this.computeAndStorageScheduler).map(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.1
            @Override // zs3.InterfaceC88525o
            public final List<TripFolder> apply(List<TripFolder> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return TripSyncManager.this.getFoldersToBeUpdated(it);
            }
        }).flatMapIterable(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.2
            @Override // zs3.InterfaceC88525o
            public final Iterable<TripFolder> apply(List<TripFolder> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).flatMap(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.3
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends JSONObject> apply(TripFolder folder) {
                Intrinsics.checkNotNullParameter(folder, "folder");
                final String tripFolderId = folder.getTripFolderId();
                AbstractC80849q<JSONObject> abstractC80849qOnTerminateDetach = TripSyncManager.this.fetchEmptyFolderDetails().observeOn(TripSyncManager.this.computeAndStorageScheduler).onTerminateDetach();
                final TripSyncManager tripSyncManager = TripSyncManager.this;
                AbstractC80849q<JSONObject> abstractC80849qDoOnNext = abstractC80849qOnTerminateDetach.doOnNext(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.3.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(JSONObject it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        tripSyncManager.mapFolderDetailsToSyncResultAndStoreTripDetails(tripFolderId, it);
                    }
                });
                final TripSyncManager tripSyncManager2 = TripSyncManager.this;
                return abstractC80849qDoOnNext.onErrorResumeNext(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.3.2
                    @Override // zs3.InterfaceC88525o
                    public final InterfaceC80854v<? extends JSONObject> apply(Throwable th4) {
                        Intrinsics.checkNotNullParameter(th4, "<unused var>");
                        Log.m40552d(tripSyncManager2.LOGGING_TAG, "fetchTripFolderDetailsFromApiInBackground() - failed to fetch trip folder details " + tripFolderId);
                        return AbstractC80849q.empty();
                    }
                });
            }
        }).toList().m255846p().m255844n(C78305b.m245982b()).m255847q(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.4
            @Override // zs3.InterfaceC88517g
            public final void accept(List<JSONObject> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.m40552d(TripSyncManager.this.LOGGING_TAG, "fetchTripFolderDetailsFromApiInBackground() - folder details fetch success");
                TripSyncManager.this.getTripSyncStateModel().getTripFoldersOnDiskChanged().onNext(Unit.f159932a);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApiInBackground.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.m40552d(TripSyncManager.this.LOGGING_TAG, "fetchTripFolderDetailsFromApiInBackground() - folder details fetch failed " + it.getLocalizedMessage());
            }
        }));
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void fetchTripFolderDetailsFromLocalStorage(@NotNull String tripFolderId, @NotNull AbstractC35179c<TripFolderDetailsSyncResult> observer) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.userState.isUserAuthenticated()) {
            TripFolder tripFolderDetails = this.jsonToFolderUtil.getTripFolderDetails(tripFolderId);
            if (tripFolderDetails != null) {
                Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromLocalStorage() - tripfolder details fetching from local storage, fetched " + tripFolderId);
                observer.onNext(new TripFolderDetailsSyncResult.Success(tripFolderDetails));
            } else {
                Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromLocalStorage() - tripfolder details fetching from local storage, folder " + tripFolderId + " not found");
            }
        } else {
            observer.onNext(new TripFolderDetailsSyncResult.Error(TripSyncError.AUTHENTICATION_ERROR));
        }
        observer.onComplete();
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager, com.expedia.bookings.androidcommon.itin.FetchTripSource
    public void fetchTripFoldersFromApi(boolean forceRefresh) {
        if (!this.networkUtil.isOnline()) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - tripfolders api call error NO_NETWORK, ending fetch");
            getTripFoldersSyncResultPairSubject().onNext(new Pair<>(new TripFoldersSyncResult.Error(TripSyncError.NO_NETWORK), Boolean.valueOf(forceRefresh)));
            return;
        }
        if (!this.userState.isUserAuthenticated()) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - user not authenticated, ending fetch");
            getTripFoldersSyncResultPairSubject().onNext(new Pair<>(new TripFoldersSyncResult.Error(TripSyncError.AUTHENTICATION_ERROR), Boolean.valueOf(forceRefresh)));
        } else {
            if (!forceRefresh && wasTripFoldersUpdatedInLastFiveMins()) {
                Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - tripfolders was updated in the last 5 mins, ending fetch");
                return;
            }
            Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - stopping background tasks");
            stopOngoingBackgroundSyncTasks();
            Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - ensuring if user account is refreshed, starting fetch trip folders api call");
            logToTelemetry("tripFolders", "SKIPPED", "call removed");
            getTripFoldersSyncResultPairSubject().onNext(new Pair<>(new TripFoldersSyncResult.Error(TripSyncError.UNKNOWN_ERROR), Boolean.valueOf(forceRefresh)));
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    public void fetchTripFoldersFromLocalStorage() {
        if (!this.userState.isUserAuthenticated()) {
            Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromApi() - user not authenticated, ending fetch");
            getTripFoldersSyncResultPairSubject().onNext(new Pair<>(new TripFoldersSyncResult.Error(TripSyncError.AUTHENTICATION_ERROR), Boolean.FALSE));
            return;
        }
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        Log.m40552d(this.LOGGING_TAG, "fetchTripFoldersFromLocalStorage() - tripfolders fetching from local storage, fetched " + tripFolders.size() + " folders");
        getTripFoldersSyncResultPairSubject().onNext(new Pair<>(new TripFoldersSyncResult.Success(tripFolders, this.tripFoldersLastUpdatedTimeUtil.fetchTripFoldersTimeStampFromStorage()), Boolean.FALSE));
    }

    @NotNull
    public final C83961b getActiveTasksDisposable() {
        return this.activeTasksDisposable;
    }

    @NotNull
    public final DateTimeSource getDateTime() {
        return this.dateTime;
    }

    @NotNull
    public final List<TripFolder> getFoldersToBeUpdated(@NotNull List<TripFolder> allFolders) {
        Intrinsics.checkNotNullParameter(allFolders, "allFolders");
        List<TripFolder> listV0 = CollectionsKt.m123319V0(CollectionsKt.m123319V0(this.tripFolderFilterUtil.filterCurrentOrUpcomingTripFolders(allFolders), this.tripFolderFilterUtil.filterPastTripFoldersToUpdate(allFolders)), this.tripFolderFilterUtil.filterCancelledTripFoldersToUpdate(allFolders));
        Log.m40552d(this.LOGGING_TAG, "fetchTripFolderDetailsFromApiInBackground() - number of folders to be updated = " + listV0.size());
        return listV0;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    @NotNull
    public C78332b<Pair<TripFoldersSyncResult, Boolean>> getTripFoldersSyncResultPairSubject() {
        return this.tripFoldersSyncResultPairSubject;
    }

    @NotNull
    public final TripSyncStateModel getTripSyncStateModel() {
        return this.tripSyncStateModel;
    }

    public final void setActiveTasksDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.activeTasksDisposable = c83961b;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.ITripSyncManager
    @NotNull
    public AbstractC80858z<TripFolderDetailsSyncResult> fetchTripFolderDetailsFromApi(@NotNull final String tripFolderId, final boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        final C78333c c78333cM246063c = C78333c.m246063c();
        Intrinsics.checkNotNullExpressionValue(c78333cM246063c, "create(...)");
        AbstractC80858z<TripFolderDetailsSyncResult> abstractC80858zM255840f = c78333cM246063c.firstOrError().m255845o(new TripFolderDetailsSyncResult.Error(TripSyncError.UNKNOWN_ERROR)).m255840f(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncManager.fetchTripFolderDetailsFromApi.5
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripSyncManager.this.fetchTripFolderDetailsFromApi(tripFolderId, c78333cM246063c, forceRefresh);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255840f, "doOnSubscribe(...)");
        return abstractC80858zM255840f;
    }
}
