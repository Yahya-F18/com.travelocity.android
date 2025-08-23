package com.expedia.bookings.sdui.repo;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewCancelSideEffectFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.sdui.triplist.PriceAlertActionData;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.trips.TripsRemoteDataSource;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.offline.events.ConstantsKt;
import com.expedia.offline.events.OfflineAppEvent;
import com.expedia.offline.events.OperationStatus;
import com.expedia.offline.events.TripsQueryType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import ma.Error;
import md0.DateRangeInput;
import md0.GraphQLPairInput;
import md0.LodgingPrepareChangeCheckoutInput;
import md0.PrepareChangeCheckoutOptionInput;
import md0.TripCreationMetadataInput;
import md0.TripItemInput;
import md0.TripsCancellationAttributesInput;
import md0.TripsPlanInput;
import md0.TripsSaveItemAttributesInput;
import md0.cr3;
import md0.e24;
import md0.zl2;
import o30.CreationQuery;
import o30.SaveItemToTripMutation;
import o30.TripsPlanQuery;
import o30.UnsaveItemFromTripMutation;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;
import p703wg.AcceptInviteMutation;
import p703wg.CancelActivityMutation;
import p703wg.CancelCarMutation;
import p703wg.CancelInsuranceMutation;
import p703wg.CreateTripInviteMutation;
import p703wg.CreateTripMutation;
import p703wg.DeleteTripMutation;
import p703wg.EditTripQuery;
import p703wg.FilteredTripsQuery;
import p703wg.FindItineraryNumberQuery;
import p703wg.InviteToTripQuery;
import p703wg.ItemEmailItineraryQuery;
import p703wg.ItemEssentialInfoQuery;
import p703wg.ItemManageBookingQuery;
import p703wg.ItemManageGuestQuery;
import p703wg.ItemPricingAndRewardsQuery;
import p703wg.ItemVoucherQuery;
import p703wg.MoveTripItemQuery;
import p703wg.MoveTripItemToTripMutation;
import p703wg.PendingInviteQuery;
import p703wg.SaveEditTripMutation;
import p703wg.SearchBookingQuery;
import p703wg.SendInviteToTripMutation;
import p703wg.SendItineraryEmailMutation;
import p703wg.TripCancelMutation;
import p703wg.TripDetailsQuery;
import p703wg.TripOverviewQuery;
import p703wg.TripsQuery;
import p703wg.UpdateItemDatesMutation;
import p703wg.UpdateItemPriceAlertStatusMutation;
import p717wv.PrepareChangeCheckoutMutation;
import p775yg.TripsMutationResponse;
import p775yg.TripsMutationToastFailureResponse;
import p775yg.TripsMutationToastSuccessResponse;
import p775yg.TripsViewCancel;
import s30.TripsAction;
import s30.TripsCreateInviteResponse;
import s30.TripsOpenRequestSystemNotificationDialogAction;
import s30.TripsToast;
import s30.TripsView;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SDUITripsViewRepo.kt */
@Metadata(m122959d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010!\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J?\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010'0%2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u001b2\b\u0010$\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J!\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b1\u00102J!\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b3\u00102J!\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b4\u00102J!\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b5\u00102J!\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b6\u00102J!\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b7\u00102J!\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b8\u00102J\u001f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u001b2\b\u0010$\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J5\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010=\u001a\u00020&2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0002¢\u0006\u0004\bA\u0010BJ+\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010=\u001a\u00020&2\u0006\u0010C\u001a\u00020&H\u0002¢\u0006\u0004\bD\u0010EJI\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010=\u001a\u00020&2\u0006\u0010F\u001a\u00020&2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0002¢\u0006\u0004\bH\u0010IJ=\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0002¢\u0006\u0004\bJ\u0010KJ+\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bL\u0010EJ+\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bM\u0010EJ+\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bN\u0010EJ3\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010O\u001a\u00020&2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bP\u0010QJ-\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bR\u0010EJ5\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bT\u0010QJ-\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bU\u0010EJ-\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bV\u0010EJ=\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b0@2\u0006\u0010W\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&2\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0XH\u0002¢\u0006\u0004\b\\\u0010]J#\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010^\u001a\u00020\u0015H\u0002¢\u0006\u0004\b_\u0010`J#\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010G\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010bJ\u0085\u0001\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010>2\b\u0010f\u001a\u0004\u0018\u00010e2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010'0%23\b\u0004\u0010l\u001a-\b\u0001\u0012\u0013\u0012\u00110\u001c¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0k\u0012\u0006\u0012\u0004\u0018\u00010'0gH\u0082\b¢\u0006\u0004\bm\u0010nJ1\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0@\"\u0004\b\u0000\u0010o*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0@H\u0002¢\u0006\u0004\bp\u0010qJ3\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010o2\b\u0010r\u001a\u0004\u0018\u00018\u00002\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010=\u001a\u00020&H\u0002¢\u0006\u0004\b=\u0010vJ+\u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0016¢\u0006\u0004\bw\u0010xJ#\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010C\u001a\u00020&H\u0016¢\u0006\u0004\by\u0010bJ=\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010&2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0016¢\u0006\u0004\bz\u0010KJ;\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0016¢\u0006\u0004\b{\u0010KJ+\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b|\u0010EJ+\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b}\u0010EJ3\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010O\u001a\u00020&2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b~\u0010QJ-\u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b\u007f\u0010EJ>\u0010\u0081\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020&0>H\u0016¢\u0006\u0005\b\u0081\u0001\u0010KJ8\u0010\u0083\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0007\u0010\u0082\u0001\u001a\u00020&H\u0016¢\u0006\u0005\b\u0083\u0001\u0010QJH\u0010\u0085\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020&0>2\u0007\u0010\u0084\u0001\u001a\u00020&H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J-\u0010\u0087\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0016¢\u0006\u0005\b\u0087\u0001\u0010EJ>\u0010\u008c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0007\u0010\u0088\u0001\u001a\u00020&2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JB\u0010\u0092\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u000e\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>2\b\u0010W\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J1\u0010\u0097\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J7\u0010\u0099\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\b\u0099\u0001\u0010QJ/\u0010\u009a\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\b\u009a\u0001\u0010EJ/\u0010\u009b\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\b\u009b\u0001\u0010EJ?\u0010\u009c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b0@2\u0006\u0010W\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&2\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0XH\u0016¢\u0006\u0005\b\u009c\u0001\u0010]J%\u0010\u009d\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&H\u0016¢\u0006\u0005\b\u009d\u0001\u0010bJ%\u0010\u009e\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010G\u001a\u00020&H\u0016¢\u0006\u0005\b\u009e\u0001\u0010bJ-\u0010\u009f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010G\u001a\u00020&2\u0006\u0010F\u001a\u00020&H\u0016¢\u0006\u0005\b\u009f\u0001\u0010EJ%\u0010 \u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\u0006\u0010^\u001a\u00020\u0015H\u0016¢\u0006\u0005\b \u0001\u0010`JP\u0010¤\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010^\u001a\u00020\u00152\t\u0010¡\u0001\u001a\u0004\u0018\u00010&2\t\u0010¢\u0001\u001a\u0004\u0018\u00010&2\u0010\u0010£\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010>H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J9\u0010§\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0010\u0010£\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010>2\u0007\u0010¦\u0001\u001a\u00020&H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J9\u0010©\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0010\u0010£\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010>2\u0007\u0010¦\u0001\u001a\u00020&H\u0016¢\u0006\u0006\b©\u0001\u0010¨\u0001J<\u0010®\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u001b0@2\u0007\u0010ª\u0001\u001a\u00020&2\u0007\u0010«\u0001\u001a\u00020\u00152\b\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J<\u0010²\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\b\u0010±\u0001\u001a\u00030°\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0006\u0010^\u001a\u00020\u0015H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J0\u0010¶\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u001b0@2\b\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010^\u001a\u00020\u0015H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001JI\u0010¸\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&2\u000e\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>H\u0016¢\u0006\u0005\b¸\u0001\u0010IJ?\u0010¹\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&2\u000e\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>H\u0016¢\u0006\u0005\b¹\u0001\u0010KJA\u0010º\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b0@2\u0006\u0010F\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010&2\u000e\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>H\u0016¢\u0006\u0005\bº\u0001\u0010KJ*\u0010½\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001b0@2\n\u0010¼\u0001\u001a\u0005\u0018\u00010»\u0001H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J-\u0010¿\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0@2\u000e\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>H\u0016¢\u0006\u0005\b¿\u0001\u0010xJQ\u0010Å\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ä\u00010\u001b0@2\u0006\u0010W\u001a\u00020&2\u0016\u0010Á\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030À\u0001\u0018\u00010>0X2\u0010\u0010Ã\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Â\u00010XH\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J#\u0010Ç\u0001\u001a\u00020 2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0096@¢\u0006\u0006\bÇ\u0001\u0010È\u0001J5\u0010É\u0001\u001a\u00020 2\u0006\u0010F\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010&2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0096@¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J3\u0010Ë\u0001\u001a\u00020 2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0096@¢\u0006\u0006\bË\u0001\u0010Ê\u0001J+\u0010Ì\u0001\u001a\u00020 2\u0006\u0010O\u001a\u00020&2\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0096@¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J6\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00012\u0006\u0010F\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>H\u0096@¢\u0006\u0006\bÏ\u0001\u0010Ê\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ð\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Ñ\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Ò\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ó\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ô\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Õ\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Ö\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010×\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010Ø\u0001R\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010Ù\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010Ú\u0001R\u001a\u0010Ü\u0001\u001a\u00030Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001¨\u0006Þ\u0001"}, m122960d2 = {"Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepoImpl;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewFactory;", "tripsViewFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "tripsToastFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerFactory;", "tripsDrawerFactory", "Lxv3/o0;", "ioScope", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewCancelSideEffectFactory;", "sduiTripsViewCancelSideEffectFactory", "Lo33/g;", "Lmd0/ir3;", "egItemCache", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerFactory;Lxv3/o0;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewCancelSideEffectFactory;Lo33/g;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "result", "Lcom/expedia/offline/events/TripsQueryType;", "query", "", "logResponseStatus", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/offline/events/TripsQueryType;)V", "Ls30/ip;", "apiTripsView", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "tripItemId", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "parseCancelMutationResponse", "(Ls30/ip;Ljava/util/Map;Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lyg/j0;", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "parseCancelTripItemMutationResponse", "(Lyg/j0;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "parseToastFromTripsViewResponse", "(Ls30/ip;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "parseSendItineraryEmailResponse", "parseUpdateEditTripResponse", "parseInviteToTripResponse", "parseCreateTripResponse", "parseMoveTripItemResponse", "parseUpdateItemDatesResponse", "Lyg/p;", "Lcom/expedia/bookings/sdui/triplist/PriceAlertActionData;", "parseUpdateItemItemPriceAlertStatusResponse", "(Lyg/p;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "userId", "", "segments", "Law3/i;", "fetchTrips", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "filter", "fetchFilteredTrips", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "tripViewId", "inviteId", "fetchTripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "fetchTripItemDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "fetchManageBooking", "fetchPricingAndRewards", "fetchItemVoucher", "essentialInfoItemId", "fetchItemEssentialInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchItemManageGuests", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "fetchItemEmailItinerary", "fetchEditTrip", "fetchInviteToTrip", "tripId", "Lma/w0;", "Lmd0/zl2;", "location", "Ls30/b6;", "fetchCreateInviteTrip", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;)Law3/i;", "tripItem", "fetchOpenMoveItem", "(Lmd0/ir3;)Law3/i;", "fetchPendingInvite", "(Ljava/lang/String;)Law3/i;", "Lma/h0;", "errors", "Lcom/apollographql/apollo/exception/ApolloException;", "apolloException", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "tripView", "Lkotlin/coroutines/Continuation;", "saveToDatabase", "handleResponse", "(Ls30/ip;Ljava/util/List;Lcom/apollographql/apollo/exception/ApolloException;Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "T", "handleLoadingAndError", "(Law3/i;)Law3/i;", "offlineData", "networkResult", "combineResults", "(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "()Ljava/lang/String;", "trips", "(Ljava/util/List;)Law3/i;", "filteredTrips", "tripOverview", "tripDetails", "manageBooking", "pricingAndRewards", "itemEssentialInfo", "itemManageGuests", "orderLineNumbers", "cancelCar", "orderLineNumber", "cancelInsurance", CancelUrlParams.orderNumber, "cancelActivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Law3/i;", "itemVoucher", "itemId", "Lmd0/m04;", C20314k.a.f69536h, "pageLocation", "tripsPlan", "(Ljava/lang/String;Lmd0/m04;Lmd0/zl2;)Law3/i;", "Lmd0/gz3;", "itemInput", "Lmd0/df1;", "newTripInputs", "saveItemToTrip", "(Lmd0/gz3;Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lmd0/cr3;", "tripEntity", "tripItemInput", "unsaveItemFromTrip", "(Lmd0/cr3;Lmd0/ir3;)Law3/i;", "itemEmailItinerary", "editTrip", "inviteToTrip", "createInviteTrip", "deleteTrip", DeepLinkConstants.TRIPS_PENDING_INVITE, "acceptInvite", "moveTripItem", "toTripId", "toTripName", "inputs", "moveTripItemToTrip", "(Lmd0/ir3;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "viewType", "searchBooking", "(Ljava/util/List;Ljava/lang/String;)Law3/i;", "findItineraryNumber", "cancellationType", "item", "Lmd0/ht3;", "cancellationAttributes", "cancelTripItem", "(Ljava/lang/String;Lmd0/ir3;Lmd0/ht3;)Law3/i;", "Lmd0/lc0;", "dateRange", "updateItemDates", "(Lmd0/lc0;Lmd0/cr3;Lmd0/ir3;)Law3/i;", "Lmd0/e24;", "alertStatus", "updateItemPriceAlertStatus", "(Lmd0/e24;Lmd0/ir3;)Law3/i;", "sendItineraryEmail", "updateEditTrip", "sendInviteToTrip", "Lmd0/yq3;", Key.METADATA, "tripCreation", "(Lmd0/yq3;)Law3/i;", "createTrip", "Lmd0/es2;", UrlParamsAndKeys.optionsParam, "Lmd0/i22;", "lodgingInput", "Lwv/a$b;", "reservationBreakfastUpgrade", "(Ljava/lang/String;Lma/w0;Lma/w0;)Law3/i;", "syncTrips", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncTripsOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncTripDetails", "syncItemEssentialInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/qm3;", "getTripStatus", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerFactory;", "Lxv3/o0;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewCancelSideEffectFactory;", "Lo33/g;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", "isTripsViewQueryPrefetch", "Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SDUITripsViewRepoImpl implements SDUITripsViewRepo {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC56960g<TripItemInput> egItemCache;

    @NotNull
    private final InterfaceC84103o0 ioScope;
    private boolean isTripsViewQueryPrefetch;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    @NotNull
    private final TripsViewOfflineDataSource offlineDataSource;

    @NotNull
    private final TripsRemoteDataSource remoteDataSource;

    @NotNull
    private final SDUITripsViewCancelSideEffectFactory sduiTripsViewCancelSideEffectFactory;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final SDUITripsDrawerFactory tripsDrawerFactory;

    @NotNull
    private final SDUITripsToastFactory tripsToastFactory;

    @NotNull
    private final SDUITripsViewFactory tripsViewFactory;

    @NotNull
    private final UserState userState;

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$filteredTrips$1 */
    public /* synthetic */ class C123951 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C123951(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.filteredTrips$combineResults$0((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl", m123675f = "SDUITripsViewRepo.kt", m123676l = {690}, m123677m = "getTripStatus")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$getTripStatus$1 */
    public static final class C123961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C123961(Continuation<? super C123961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SDUITripsViewRepoImpl.this.getTripStatus(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleLoadingAndError$1", m123675f = "SDUITripsViewRepo.kt", m123676l = {1017}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleLoadingAndError$1 */
    public static final class C123971<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends T>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C123971(Continuation<? super C123971> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C123971 c123971 = SDUITripsViewRepoImpl.this.new C123971(continuation);
            c123971.L$0 = interfaceC5606j;
            c123971.L$1 = th4;
            return c123971.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                Throwable th4 = (Throwable) this.L$1;
                SDUITripsViewRepoImpl.this.nonFatalLogger.logException(th4);
                EGResult.Error error = new EGResult.Error(null, th4);
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(error, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleLoadingAndError$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {1018}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleLoadingAndError$2 */
    public static final class C123982<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends T>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C123982(Continuation<? super C123982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123982 c123982 = new C123982(continuation);
            c123982.L$0 = obj;
            return c123982;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C123982) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                EGResult.Loading loading = new EGResult.Loading(null);
                this.label = 1;
                if (interfaceC5606j.emit(loading, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleResponse$1", m123675f = "SDUITripsViewRepo.kt", m123676l = {1008}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$handleResponse$1 */
    public static final class C123991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<SDUITripsView, Continuation<? super Unit>, Object> $saveToDatabase;
        final /* synthetic */ SDUITripsView $tripsView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C123991(Function2<? super SDUITripsView, ? super Continuation<? super Unit>, ? extends Object> function2, SDUITripsView sDUITripsView, Continuation<? super C123991> continuation) {
            super(2, continuation);
            this.$saveToDatabase = function2;
            this.$tripsView = sDUITripsView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C123991(this.$saveToDatabase, this.$tripsView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function2<SDUITripsView, Continuation<? super Unit>, Object> function2 = this.$saveToDatabase;
                SDUITripsView sDUITripsView = this.$tripsView;
                this.label = 1;
                if (function2.invoke(sDUITripsView, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$saveToDatabase.invoke(this.$tripsView, this);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C123991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$itemEmailItinerary$1 */
    public /* synthetic */ class C124001 extends AdaptedFunctionReference implements Function3<SDUITripsDrawer, EGResult<? extends SDUITripsDrawer>, Continuation<? super EGResult<? extends SDUITripsDrawer>>, Object>, SuspendFunction {
        public C124001(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsDrawer sDUITripsDrawer, EGResult<SDUITripsDrawer> eGResult, Continuation<? super EGResult<SDUITripsDrawer>> continuation) {
            return SDUITripsViewRepoImpl.itemEmailItinerary$combineResults$16((SDUITripsViewRepoImpl) this.receiver, sDUITripsDrawer, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsDrawer sDUITripsDrawer, EGResult<? extends SDUITripsDrawer> eGResult, Continuation<? super EGResult<? extends SDUITripsDrawer>> continuation) {
            return invoke2(sDUITripsDrawer, (EGResult<SDUITripsDrawer>) eGResult, (Continuation<? super EGResult<SDUITripsDrawer>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$itemEssentialInfo$1 */
    public /* synthetic */ class C124011 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124011(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.itemEssentialInfo$combineResults$5((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$itemManageGuests$1 */
    public /* synthetic */ class C124021 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124021(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.itemManageGuests$combineResults$6((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$itemVoucher$1 */
    public /* synthetic */ class C124031 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124031(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.itemVoucher$combineResults$10((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$manageBooking$1 */
    public /* synthetic */ class C124041 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124041(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.manageBooking$combineResults$3((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$parseCancelMutationResponse$1", m123675f = "SDUITripsViewRepo.kt", m123676l = {713}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$parseCancelMutationResponse$1 */
    public static final class C124051 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripItemId;
        final /* synthetic */ SDUITripsView $tripsView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124051(String str, SDUITripsView sDUITripsView, Continuation<? super C124051> continuation) {
            super(2, continuation);
            this.$tripItemId = str;
            this.$tripsView = sDUITripsView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SDUITripsViewRepoImpl.this.new C124051(this.$tripItemId, this.$tripsView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripsViewOfflineDataSource tripsViewOfflineDataSource = SDUITripsViewRepoImpl.this.offlineDataSource;
                String str = this.$tripItemId;
                SDUITripsView sDUITripsView = this.$tripsView;
                this.label = 1;
                if (tripsViewOfflineDataSource.saveManageBooking(str, sDUITripsView, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C124051) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$pricingAndRewards$1 */
    public /* synthetic */ class C124061 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124061(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.pricingAndRewards$combineResults$4((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl", m123675f = "SDUITripsViewRepo.kt", m123676l = {680}, m123677m = "syncItemEssentialInfo")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$1 */
    public static final class C124071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C124071(Continuation<? super C124071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SDUITripsViewRepoImpl.this.syncItemEssentialInfo(null, null, null, this);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl", m123675f = "SDUITripsViewRepo.kt", m123676l = {665}, m123677m = "syncTripDetails")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTripDetails$1 */
    public static final class C124081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C124081(Continuation<? super C124081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SDUITripsViewRepoImpl.this.syncTripDetails(null, null, null, this);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl", m123675f = "SDUITripsViewRepo.kt", m123676l = {630}, m123677m = "syncTrips")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$1 */
    public static final class C124091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C124091(Continuation<? super C124091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SDUITripsViewRepoImpl.this.syncTrips(null, this);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl", m123675f = "SDUITripsViewRepo.kt", m123676l = {645}, m123677m = "syncTripsOverview")
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTripsOverview$1 */
    public static final class C124101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C124101(Continuation<? super C124101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SDUITripsViewRepoImpl.this.syncTripsOverview(null, null, null, this);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripDetails$1 */
    public /* synthetic */ class C124111 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124111(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.tripDetails$combineResults$2((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripOverview$1 */
    public /* synthetic */ class C124121 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124121(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.tripOverview$combineResults$1((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    /* compiled from: SDUITripsViewRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$trips$1 */
    public /* synthetic */ class C124131 extends AdaptedFunctionReference implements Function3<SDUITripsView, EGResult<? extends SDUITripsView>, Continuation<? super EGResult<? extends SDUITripsView>>, Object>, SuspendFunction {
        public C124131(Object obj) {
            super(3, obj, SDUITripsViewRepoImpl.class, "combineResults", "combineResults(Ljava/lang/Object;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(SDUITripsView sDUITripsView, EGResult<SDUITripsView> eGResult, Continuation<? super EGResult<SDUITripsView>> continuation) {
            return SDUITripsViewRepoImpl.trips$combineResults((SDUITripsViewRepoImpl) this.receiver, sDUITripsView, eGResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SDUITripsView sDUITripsView, EGResult<? extends SDUITripsView> eGResult, Continuation<? super EGResult<? extends SDUITripsView>> continuation) {
            return invoke2(sDUITripsView, (EGResult<SDUITripsView>) eGResult, (Continuation<? super EGResult<SDUITripsView>>) continuation);
        }
    }

    public SDUITripsViewRepoImpl(@NotNull TripsRemoteDataSource remoteDataSource, @NotNull TripsViewOfflineDataSource offlineDataSource, @NotNull UserState userState, @NotNull SDUITripsViewFactory tripsViewFactory, @NotNull SDUITripsToastFactory tripsToastFactory, @NotNull SDUITripsDrawerFactory tripsDrawerFactory, @NotNull InterfaceC84103o0 ioScope, @NotNull NonFatalLogger nonFatalLogger, @NotNull SDUITripsViewCancelSideEffectFactory sduiTripsViewCancelSideEffectFactory, @NotNull InterfaceC56960g<TripItemInput> egItemCache, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tripsViewFactory, "tripsViewFactory");
        Intrinsics.checkNotNullParameter(tripsToastFactory, "tripsToastFactory");
        Intrinsics.checkNotNullParameter(tripsDrawerFactory, "tripsDrawerFactory");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(sduiTripsViewCancelSideEffectFactory, "sduiTripsViewCancelSideEffectFactory");
        Intrinsics.checkNotNullParameter(egItemCache, "egItemCache");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.remoteDataSource = remoteDataSource;
        this.offlineDataSource = offlineDataSource;
        this.userState = userState;
        this.tripsViewFactory = tripsViewFactory;
        this.tripsToastFactory = tripsToastFactory;
        this.tripsDrawerFactory = tripsDrawerFactory;
        this.ioScope = ioScope;
        this.nonFatalLogger = nonFatalLogger;
        this.sduiTripsViewCancelSideEffectFactory = sduiTripsViewCancelSideEffectFactory;
        this.egItemCache = egItemCache;
        this.systemEventLogger = systemEventLogger;
        this.isTripsViewQueryPrefetch = true;
    }

    private final <T> EGResult<T> combineResults(T offlineData, EGResult<? extends T> networkResult) {
        if (networkResult instanceof EGResult.Loading) {
            return new EGResult.Loading(offlineData);
        }
        if (networkResult instanceof EGResult.Success) {
            return offlineData == null ? (EGResult.Success) networkResult : new EGResult.Success(offlineData);
        }
        if (networkResult instanceof EGResult.Error) {
            return EGResult.Error.copy$default((EGResult.Error) networkResult, offlineData, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final InterfaceC5604i<EGResult<TripsCreateInviteResponse>> fetchCreateInviteTrip(String tripId, String filter, AbstractC46506w0<? extends zl2> location) {
        final InterfaceC5604i<C46469e<CreateTripInviteMutation.Data>> interfaceC5604iCreateInviteTrip = this.remoteDataSource.createInviteTrip(tripId, filter, location);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends TripsCreateInviteResponse>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2 */
            public static final class C123502<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123502.this.emit(null, this);
                    }
                }

                public C123502(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1.C123502.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1.C123502.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L6d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r5 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r7 = r6.data
                        wg.e$c r7 = (p703wg.CreateTripInviteMutation.Data) r7
                        r2 = 0
                        if (r7 == 0) goto L4a
                        wg.e$b r7 = r7.getCreateTripInvite()
                        if (r7 == 0) goto L4a
                        s30.b6 r7 = r7.getTripsCreateInviteResponse()
                        goto L4b
                    L4a:
                        r7 = r2
                    L4b:
                        if (r7 != 0) goto L5e
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r7 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r4 = r6.exception
                        if (r4 == 0) goto L54
                        goto L5a
                    L54:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r4 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L5a:
                        r7.<init>(r2, r4)
                        goto L64
                    L5e:
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r7)
                        r7 = r6
                    L64:
                        r0.label = r3
                        java.lang.Object r5 = r5.emit(r7, r0)
                        if (r5 != r1) goto L6d
                        return r1
                    L6d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchCreateInviteTrip$$inlined$map$1.C123502.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends TripsCreateInviteResponse>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCreateInviteTrip.collect(new C123502(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsDrawer>> fetchEditTrip(String tripViewId, String filter) {
        final InterfaceC5604i<C46469e<EditTripQuery.Data>> interfaceC5604iEditTrip = this.remoteDataSource.editTrip(tripViewId, filter);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2 */
            public static final class C123512<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123512.this.emit(null, this);
                    }
                }

                public C123512(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1.C123512.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1.C123512.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.i$b r2 = (p703wg.EditTripQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.i$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.i$c r2 = r2.getEdit()
                        if (r2 == 0) goto L50
                        s30.b5 r2 = r2.getTripsComposableDrawer()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L74
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.create(r2)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L74:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L7d
                        return r1
                    L7d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchEditTrip$$inlined$map$1.C123512.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iEditTrip.collect(new C123512(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5604i<EGResult<SDUITripsView>> fetchFilteredTrips(final String userId, final String filter) {
        final InterfaceC5604i<C46469e<FilteredTripsQuery.Data>> interfaceC5604iFilteredTrips = this.remoteDataSource.filteredTrips(filter);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2 */
            public static final class C123522<T> implements InterfaceC5606j {
                final /* synthetic */ String $filter$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $userId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123522.this.emit(null, this);
                    }
                }

                public C123522(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$userId$inlined = str;
                    this.$filter$inlined = str2;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                    /*
                        r17 = this;
                        r0 = r17
                        r1 = r19
                        boolean r2 = r1 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1.C123522.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2$1 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1.C123522.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2$1 r2 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto La1
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r18
                        ma.e r4 = (ma.C46469e) r4
                        D extends ma.u0$a r6 = r4.data
                        wg.j$b r6 = (p703wg.FilteredTripsQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L57
                        wg.j$d r6 = r6.getTrips()
                        if (r6 == 0) goto L57
                        wg.j$c r6 = r6.getFiltered()
                        if (r6 == 0) goto L57
                        s30.ip r6 = r6.getTripsView()
                        goto L58
                    L57:
                        r6 = r7
                    L58:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        java.util.List<ma.h0> r9 = r4.errors
                        com.apollographql.apollo.exception.ApolloException r10 = r4.exception
                        java.util.Map<java.lang.String, java.lang.Object> r4 = r4.extensions
                        if (r6 != 0) goto L6f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r10 == 0) goto L67
                        goto L6b
                    L67:
                        java.io.IOException r10 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r9)
                    L6b:
                        r0.<init>(r7, r10)
                        goto L98
                    L6f:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r7 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r8)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r10 = r7.create(r6, r4)
                        xv3.o0 r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r8)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$lambda$60$$inlined$handleResponse$1 r14 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$lambda$60$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r0.this$0
                        java.lang.String r13 = r0.$userId$inlined
                        java.lang.String r0 = r0.$filter$inlined
                        r11 = 0
                        r9 = r14
                        r14 = r0
                        r9.<init>(r10, r11, r12, r13, r14)
                        r14 = r9
                        r15 = 3
                        r16 = 0
                        r12 = 0
                        r13 = 0
                        r11 = r4
                        xv3.C84078i.m264603d(r11, r12, r13, r14, r15, r16)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r0.<init>(r10)
                    L98:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r0, r2)
                        if (r0 != r3) goto La1
                        return r3
                    La1:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchFilteredTrips$$inlined$map$1.C123522.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iFilteredTrips.collect(new C123522(interfaceC5606j, this, userId, filter), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsDrawer>> fetchInviteToTrip(String tripViewId, String filter) {
        final InterfaceC5604i<C46469e<InviteToTripQuery.Data>> interfaceC5604iInviteToTrip = this.remoteDataSource.inviteToTrip(tripViewId, filter);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2 */
            public static final class C123542<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123542.this.emit(null, this);
                    }
                }

                public C123542(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1.C123542.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1.C123542.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L78
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.l$b r2 = (p703wg.InviteToTripQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.l$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.l$c r2 = r2.getInvite()
                        if (r2 == 0) goto L50
                        s30.b5 r2 = r2.getTripsComposableDrawer()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L5f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                        r5.<init>(r4, r6)
                        goto L6f
                    L5f:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.create(r2)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L6f:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L78
                        return r1
                    L78:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchInviteToTrip$$inlined$map$1.C123542.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iInviteToTrip.collect(new C123542(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsDrawer>> fetchItemEmailItinerary(final String tripViewId, final String tripItemId, String filter) {
        final InterfaceC5604i<C46469e<ItemEmailItineraryQuery.Data>> interfaceC5604iItemEmailItinerary = this.remoteDataSource.itemEmailItinerary(tripViewId, tripItemId, filter);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2 */
            public static final class C123552<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ String $tripViewId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123552.this.emit(null, this);
                    }
                }

                public C123552(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripViewId$inlined = str;
                    this.$tripItemId$inlined = str2;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                    /*
                        r18 = this;
                        r0 = r18
                        r1 = r20
                        boolean r2 = r1 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1.C123552.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2$1 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1.C123552.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2$1 r2 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto La0
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r19
                        ma.e r4 = (ma.C46469e) r4
                        D extends ma.u0$a r6 = r4.data
                        wg.m$b r6 = (p703wg.ItemEmailItineraryQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L57
                        wg.m$d r6 = r6.getTrip()
                        if (r6 == 0) goto L57
                        wg.m$c r6 = r6.getItemEmailItinerary()
                        if (r6 == 0) goto L57
                        s30.b5 r6 = r6.getTripsComposableDrawer()
                        goto L58
                    L57:
                        r6 = r7
                    L58:
                        if (r6 != 0) goto L6b
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r6 = r4.exception
                        if (r6 == 0) goto L61
                        goto L67
                    L61:
                        java.util.List<ma.h0> r4 = r4.errors
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r4)
                    L67:
                        r0.<init>(r7, r6)
                        goto L97
                    L6b:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r0.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r4)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r11 = r4.create(r6)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r0.this$0
                        xv3.o0 r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r4)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1 r15 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        java.lang.String r9 = r0.$tripViewId$inlined
                        java.lang.String r10 = r0.$tripItemId$inlined
                        r12 = 0
                        r7 = r15
                        r7.<init>(r8, r9, r10, r11, r12)
                        r16 = 3
                        r17 = 0
                        r13 = 0
                        r14 = 0
                        r12 = r4
                        xv3.C84078i.m264603d(r12, r13, r14, r15, r16, r17)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r0.<init>(r11)
                    L97:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r0, r2)
                        if (r0 != r3) goto La0
                        return r3
                    La0:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$$inlined$map$1.C123552.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iItemEmailItinerary.collect(new C123552(interfaceC5606j, this, tripViewId, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchItemEssentialInfo(final String essentialInfoItemId, String tripViewId, String tripItemId) {
        final InterfaceC5604i<C46469e<ItemEssentialInfoQuery.Data>> interfaceC5604iItemEssentialInfo = this.remoteDataSource.itemEssentialInfo(essentialInfoItemId, tripViewId, tripItemId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2 */
            public static final class C123562<T> implements InterfaceC5606j {
                final /* synthetic */ String $essentialInfoItemId$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123562.this.emit(null, this);
                    }
                }

                public C123562(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$essentialInfoItemId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1.C123562.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1.C123562.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.n$b r2 = (p703wg.ItemEssentialInfoQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.n$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.n$c r2 = r2.getItemEssentialInfo()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$lambda$72$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$lambda$72$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$essentialInfoItemId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEssentialInfo$$inlined$map$1.C123562.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iItemEssentialInfo.collect(new C123562(interfaceC5606j, this, essentialInfoItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchItemManageGuests(final String tripViewId, String filter) {
        final InterfaceC5604i<C46469e<ItemManageGuestQuery.Data>> interfaceC5604iItemManageGuests = this.remoteDataSource.itemManageGuests(tripViewId, filter);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2 */
            public static final class C123582<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripViewId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123582.this.emit(null, this);
                    }
                }

                public C123582(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripViewId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1.C123582.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1.C123582.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.p$b r2 = (p703wg.ItemManageGuestQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.p$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.p$c r2 = r2.getManageGuests()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$lambda$74$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$lambda$74$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$tripViewId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemManageGuests$$inlined$map$1.C123582.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iItemManageGuests.collect(new C123582(interfaceC5606j, this, tripViewId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchItemVoucher(String tripViewId, final String tripItemId) {
        final InterfaceC5604i<C46469e<ItemVoucherQuery.Data>> interfaceC5604iItemVoucher = this.remoteDataSource.itemVoucher(tripViewId, tripItemId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2 */
            public static final class C123602<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123602.this.emit(null, this);
                    }
                }

                public C123602(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1.C123602.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1.C123602.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.r$b r2 = (p703wg.ItemVoucherQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.r$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.r$c r2 = r2.getItemVoucher()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$lambda$70$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$lambda$70$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$tripItemId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemVoucher$$inlined$map$1.C123602.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iItemVoucher.collect(new C123602(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchManageBooking(String tripViewId, final String tripItemId) {
        final InterfaceC5604i<C46469e<ItemManageBookingQuery.Data>> interfaceC5604iManageBooking = this.remoteDataSource.manageBooking(tripViewId, tripItemId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2 */
            public static final class C123622<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123622.this.emit(null, this);
                    }
                }

                public C123622(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1.C123622.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1.C123622.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.o$b r2 = (p703wg.ItemManageBookingQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.o$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.o$c r2 = r2.getItemManageBooking()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$lambda$66$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$lambda$66$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$tripItemId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchManageBooking$$inlined$map$1.C123622.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iManageBooking.collect(new C123622(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsDrawer>> fetchOpenMoveItem(TripItemInput tripItem) {
        final InterfaceC5604i<C46469e<MoveTripItemQuery.Data>> interfaceC5604iMoveTripItem = this.remoteDataSource.moveTripItem(tripItem);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2 */
            public static final class C123642<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123642.this.emit(null, this);
                    }
                }

                public C123642(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1.C123642.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1.C123642.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L78
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.s$b r2 = (p703wg.MoveTripItemQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.s$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.s$c r2 = r2.getMoveTripItem()
                        if (r2 == 0) goto L50
                        s30.b5 r2 = r2.getTripsComposableDrawer()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L5f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                        r5.<init>(r4, r6)
                        goto L6f
                    L5f:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.create(r2)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L6f:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L78
                        return r1
                    L78:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchOpenMoveItem$$inlined$map$1.C123642.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iMoveTripItem.collect(new C123642(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchPendingInvite(final String inviteId) {
        final InterfaceC5604i<C46469e<PendingInviteQuery.Data>> interfaceC5604iPendingInvite = this.remoteDataSource.pendingInvite(inviteId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2 */
            public static final class C123652<T> implements InterfaceC5606j {
                final /* synthetic */ String $inviteId$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123652.this.emit(null, this);
                    }
                }

                public C123652(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$inviteId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1.C123652.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1.C123652.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.u$b r2 = (p703wg.PendingInviteQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.u$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.u$c r2 = r2.getPendingInvite()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$lambda$81$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$lambda$81$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$inviteId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPendingInvite$$inlined$map$1.C123652.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iPendingInvite.collect(new C123652(interfaceC5606j, this, inviteId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchPricingAndRewards(String tripViewId, final String tripItemId) {
        final InterfaceC5604i<C46469e<ItemPricingAndRewardsQuery.Data>> interfaceC5604iPricingAndRewards = this.remoteDataSource.pricingAndRewards(tripViewId, tripItemId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2 */
            public static final class C123672<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123672.this.emit(null, this);
                    }
                }

                public C123672(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1.C123672.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1.C123672.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L92
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        D extends ma.u0$a r2 = r13.data
                        wg.q$b r2 = (p703wg.ItemPricingAndRewardsQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.q$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.q$c r2 = r2.getItemPricingAndRewards()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.util.List<ma.h0> r6 = r13.errors
                        com.apollographql.apollo.exception.ApolloException r7 = r13.exception
                        java.util.Map<java.lang.String, java.lang.Object> r13 = r13.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r7 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r7 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L64:
                        r12.<init>(r4, r7)
                        goto L89
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r13 = r6.create(r2, r13)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$lambda$68$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$lambda$68$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r12 = r12.$tripItemId$inlined
                        r9.<init>(r13, r4, r2, r12)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r12.<init>(r13)
                    L89:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r12, r0)
                        if (r12 != r1) goto L92
                        return r1
                    L92:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchPricingAndRewards$$inlined$map$1.C123672.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iPricingAndRewards.collect(new C123672(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchTripItemDetails(String tripViewId, final String tripItemId, final List<String> segments) {
        final InterfaceC5604i<C46469e<TripDetailsQuery.Data>> interfaceC5604iTripItemDetails = this.remoteDataSource.tripItemDetails(tripViewId, tripItemId, segments);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2 */
            public static final class C123692<T> implements InterfaceC5606j {
                final /* synthetic */ List $segments$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123692.this.emit(null, this);
                    }
                }

                public C123692(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, List list) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                    this.$segments$inlined = list;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                    /*
                        r17 = this;
                        r0 = r17
                        r1 = r19
                        boolean r2 = r1 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1.C123692.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2$1 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1.C123692.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2$1 r2 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto La1
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r18
                        ma.e r4 = (ma.C46469e) r4
                        D extends ma.u0$a r6 = r4.data
                        wg.c0$b r6 = (p703wg.TripDetailsQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L57
                        wg.c0$d r6 = r6.getTrip()
                        if (r6 == 0) goto L57
                        wg.c0$c r6 = r6.getItemDetails()
                        if (r6 == 0) goto L57
                        s30.ip r6 = r6.getTripsView()
                        goto L58
                    L57:
                        r6 = r7
                    L58:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        java.util.List<ma.h0> r9 = r4.errors
                        com.apollographql.apollo.exception.ApolloException r10 = r4.exception
                        java.util.Map<java.lang.String, java.lang.Object> r4 = r4.extensions
                        if (r6 != 0) goto L6f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r10 == 0) goto L67
                        goto L6b
                    L67:
                        java.io.IOException r10 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r9)
                    L6b:
                        r0.<init>(r7, r10)
                        goto L98
                    L6f:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r7 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r8)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r10 = r7.create(r6, r4)
                        xv3.o0 r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r8)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$lambda$64$$inlined$handleResponse$1 r14 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$lambda$64$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r0.this$0
                        java.lang.String r13 = r0.$tripItemId$inlined
                        java.util.List r0 = r0.$segments$inlined
                        r11 = 0
                        r9 = r14
                        r14 = r0
                        r9.<init>(r10, r11, r12, r13, r14)
                        r14 = r9
                        r15 = 3
                        r16 = 0
                        r12 = 0
                        r13 = 0
                        r11 = r4
                        xv3.C84078i.m264603d(r11, r12, r13, r14, r15, r16)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r0.<init>(r10)
                    L98:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r0, r2)
                        if (r0 != r3) goto La1
                        return r3
                    La1:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripItemDetails$$inlined$map$1.C123692.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C123692(interfaceC5606j, this, tripItemId, segments), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC5604i fetchTripItemDetails$default(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list = null;
        }
        return sDUITripsViewRepoImpl.fetchTripItemDetails(str, str2, list);
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchTripOverview(final String userId, final String tripViewId, String inviteId, final List<String> segments) {
        final InterfaceC5604i<C46469e<TripOverviewQuery.Data>> interfaceC5604iTripOverview = this.remoteDataSource.tripOverview(tripViewId, inviteId, segments);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2 */
            public static final class C123712<T> implements InterfaceC5606j {
                final /* synthetic */ List $segments$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripViewId$inlined;
                final /* synthetic */ String $userId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123712.this.emit(null, this);
                    }
                }

                public C123712(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2, List list) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$userId$inlined = str;
                    this.$tripViewId$inlined = str2;
                    this.$segments$inlined = list;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                    /*
                        r17 = this;
                        r0 = r17
                        r1 = r19
                        boolean r2 = r1 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1.C123712.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2$1 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1.C123712.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2$1 r2 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto La2
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r18
                        ma.e r4 = (ma.C46469e) r4
                        D extends ma.u0$a r6 = r4.data
                        wg.d0$b r6 = (p703wg.TripOverviewQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L57
                        wg.d0$d r6 = r6.getTrip()
                        if (r6 == 0) goto L57
                        wg.d0$c r6 = r6.getOverview()
                        if (r6 == 0) goto L57
                        s30.ip r6 = r6.getTripsView()
                        goto L58
                    L57:
                        r6 = r7
                    L58:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        java.util.List<ma.h0> r9 = r4.errors
                        com.apollographql.apollo.exception.ApolloException r10 = r4.exception
                        java.util.Map<java.lang.String, java.lang.Object> r4 = r4.extensions
                        if (r6 != 0) goto L6f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r10 == 0) goto L67
                        goto L6b
                    L67:
                        java.io.IOException r10 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r9)
                    L6b:
                        r0.<init>(r7, r10)
                        goto L99
                    L6f:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r7 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r8)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r10 = r7.create(r6, r4)
                        xv3.o0 r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r8)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$lambda$62$$inlined$handleResponse$1 r14 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$lambda$62$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r0.this$0
                        java.lang.String r13 = r0.$userId$inlined
                        r9 = r14
                        java.lang.String r14 = r0.$tripViewId$inlined
                        java.util.List r15 = r0.$segments$inlined
                        r11 = 0
                        r9.<init>(r10, r11, r12, r13, r14, r15)
                        r15 = 3
                        r16 = 0
                        r12 = 0
                        r13 = 0
                        r11 = r4
                        r14 = r9
                        xv3.C84078i.m264603d(r11, r12, r13, r14, r15, r16)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r0.<init>(r10)
                    L99:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r0, r2)
                        if (r0 != r3) goto La2
                        return r3
                    La2:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTripOverview$$inlined$map$1.C123712.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripOverview.collect(new C123712(interfaceC5606j, this, userId, tripViewId, segments), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC5604i fetchTripOverview$default(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        return sDUITripsViewRepoImpl.fetchTripOverview(str, str2, str3, list);
    }

    private final InterfaceC5604i<EGResult<SDUITripsView>> fetchTrips(final String userId, final List<String> segments) {
        final InterfaceC5604i<C46469e<TripsQuery.Data>> interfaceC5604iTrips = this.remoteDataSource.trips(this.isTripsViewQueryPrefetch, segments);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2 */
            public static final class C123732<T> implements InterfaceC5606j {
                final /* synthetic */ List $segments$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $userId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123732.this.emit(null, this);
                    }
                }

                public C123732(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, List list) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$userId$inlined = str;
                    this.$segments$inlined = list;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                    /*
                        r17 = this;
                        r0 = r17
                        r1 = r19
                        boolean r2 = r1 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1.C123732.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2$1 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1.C123732.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2$1 r2 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto La7
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r18
                        ma.e r4 = (ma.C46469e) r4
                        D extends ma.u0$a r6 = r4.data
                        wg.e0$c r6 = (p703wg.TripsQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L57
                        wg.e0$d r6 = r6.getTrips()
                        if (r6 == 0) goto L57
                        wg.e0$b r6 = r6.getCustomer()
                        if (r6 == 0) goto L57
                        s30.ip r6 = r6.getTripsView()
                        goto L58
                    L57:
                        r6 = r7
                    L58:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        r9 = 0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$setTripsViewQueryPrefetch$p(r8, r9)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r8 = r0.this$0
                        java.util.List<ma.h0> r9 = r4.errors
                        com.apollographql.apollo.exception.ApolloException r10 = r4.exception
                        java.util.Map<java.lang.String, java.lang.Object> r4 = r4.extensions
                        if (r6 != 0) goto L75
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r10 == 0) goto L6d
                        goto L71
                    L6d:
                        java.io.IOException r10 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r9)
                    L71:
                        r0.<init>(r7, r10)
                        goto L9e
                    L75:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r7 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r8)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r10 = r7.create(r6, r4)
                        xv3.o0 r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r8)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$lambda$58$$inlined$handleResponse$1 r14 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$lambda$58$$inlined$handleResponse$1
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r0.this$0
                        java.lang.String r13 = r0.$userId$inlined
                        java.util.List r0 = r0.$segments$inlined
                        r11 = 0
                        r9 = r14
                        r14 = r0
                        r9.<init>(r10, r11, r12, r13, r14)
                        r14 = r9
                        r15 = 3
                        r16 = 0
                        r12 = 0
                        r13 = 0
                        r11 = r4
                        xv3.C84078i.m264603d(r11, r12, r13, r14, r15, r16)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r0 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r0.<init>(r10)
                    L9e:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r0, r2)
                        if (r0 != r3) goto La7
                        return r3
                    La7:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchTrips$$inlined$map$1.C123732.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTrips.collect(new C123732(interfaceC5606j, this, userId, segments), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC5604i fetchTrips$default(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        return sDUITripsViewRepoImpl.fetchTrips(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object filteredTrips$combineResults$0(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    private final <T> InterfaceC5604i<EGResult<T>> handleLoadingAndError(InterfaceC5604i<? extends EGResult<? extends T>> interfaceC5604i) {
        return C5608k.m25671V(C5608k.m25688g(interfaceC5604i, new C123971(null)), new C123982(null));
    }

    private final EGResult<SDUITripsView> handleResponse(TripsView apiTripsView, List<Error> errors, ApolloException apolloException, Map<String, ? extends Object> extensions, Function2<? super SDUITripsView, ? super Continuation<? super Unit>, ? extends Object> saveToDatabase) {
        if (apiTripsView != null) {
            SDUITripsView sDUITripsViewCreate = this.tripsViewFactory.create(apiTripsView, extensions);
            C84086k.m264625d(this.ioScope, null, null, new C123991(saveToDatabase, sDUITripsViewCreate, null), 3, null);
            return new EGResult.Success(sDUITripsViewCreate);
        }
        Throwable iOException = apolloException;
        if (apolloException == null) {
            iOException = ApolloExtensionsKt.toIOException(errors);
        }
        return new EGResult.Error(null, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object itemEmailItinerary$combineResults$16(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsDrawer sDUITripsDrawer, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsDrawer, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object itemEssentialInfo$combineResults$5(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object itemManageGuests$combineResults$6(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object itemVoucher$combineResults$10(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    private final void logResponseStatus(EGResult<SDUITripsView> result, TripsQueryType query) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, OfflineAppEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a(ConstantsKt.OPERATION, query.getQueryType()), TuplesKt.m122991a(ConstantsKt.STATUS, result instanceof EGResult.Success ? OperationStatus.SUCCESS.getStatus() : OperationStatus.FAILED.getStatus())), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object manageBooking$combineResults$3(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUIToast> parseCancelMutationResponse(TripsView apiTripsView, Map<String, ? extends Object> extensions, String tripItemId) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        SDUIToast sDUIToastCreate = null;
        SDUITripsView sDUITripsViewCreate = apiTripsView != null ? this.tripsViewFactory.create(apiTripsView, extensions) : null;
        if (sDUITripsViewCreate != null) {
            C84086k.m264625d(this.ioScope, null, null, new C124051(tripItemId, sDUITripsViewCreate, null), 3, null);
        }
        if (apiTripsView != null && (toast = apiTripsView.getToast()) != null && (tripsToast = toast.getTripsToast()) != null) {
            sDUIToastCreate = this.tripsToastFactory.create(tripsToast);
        }
        return new EGResult.Success(sDUIToastCreate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUITripsSideEffect> parseCancelTripItemMutationResponse(TripsViewCancel apiTripsView) {
        List<TripsViewCancel.TripsSideEffect> listM268231b;
        TripsViewCancel.TripsSideEffect tripsSideEffect;
        return new EGResult.Success((apiTripsView == null || (listM268231b = apiTripsView.m268231b()) == null || (tripsSideEffect = listM268231b.get(0)) == null) ? null : this.sduiTripsViewCancelSideEffectFactory.create(tripsSideEffect));
    }

    private final EGResult<SDUIToast> parseCreateTripResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUIToast> parseInviteToTripResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUIToast> parseMoveTripItemResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUIToast> parseSendItineraryEmailResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    private final EGResult<SDUIToast> parseToastFromTripsViewResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    private final EGResult<SDUIToast> parseUpdateEditTripResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<SDUIToast> parseUpdateItemDatesResponse(TripsView apiTripsView) {
        TripsView.Toast toast;
        TripsToast tripsToast;
        return new EGResult.Success((apiTripsView == null || (toast = apiTripsView.getToast()) == null || (tripsToast = toast.getTripsToast()) == null) ? null : this.tripsToastFactory.create(tripsToast));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<PriceAlertActionData> parseUpdateItemItemPriceAlertStatusResponse(TripsMutationResponse apiTripsView) {
        TripsToast tripsToast;
        TripsMutationToastSuccessResponse tripsMutationToastSuccessResponse;
        TripsMutationToastSuccessResponse.Toast toast;
        TripsMutationToastSuccessResponse tripsMutationToastSuccessResponse2;
        TripsMutationToastSuccessResponse.NullableAction nullableAction;
        TripsAction tripsAction;
        TripsMutationToastFailureResponse tripsMutationToastFailureResponse;
        TripsMutationToastFailureResponse.Toast toast2;
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction = null;
        if (apiTripsView == null || (tripsMutationToastFailureResponse = apiTripsView.getTripsMutationToastFailureResponse()) == null || (toast2 = tripsMutationToastFailureResponse.getToast()) == null || (tripsToast = toast2.getTripsToast()) == null) {
            tripsToast = (apiTripsView == null || (tripsMutationToastSuccessResponse = apiTripsView.getTripsMutationToastSuccessResponse()) == null || (toast = tripsMutationToastSuccessResponse.getToast()) == null) ? null : toast.getTripsToast();
        }
        SDUIToast sDUIToastCreate = tripsToast != null ? this.tripsToastFactory.create(tripsToast) : null;
        if (apiTripsView != null && (tripsMutationToastSuccessResponse2 = apiTripsView.getTripsMutationToastSuccessResponse()) != null && (nullableAction = tripsMutationToastSuccessResponse2.getNullableAction()) != null && (tripsAction = nullableAction.getTripsAction()) != null) {
            tripsOpenRequestSystemNotificationDialogAction = tripsAction.getTripsOpenRequestSystemNotificationDialogAction();
        }
        return new EGResult.Success(new PriceAlertActionData(sDUIToastCreate, tripsOpenRequestSystemNotificationDialogAction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object pricingAndRewards$combineResults$4(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object tripDetails$combineResults$2(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object tripOverview$combineResults$1(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object trips$combineResults(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, SDUITripsView sDUITripsView, EGResult eGResult, Continuation continuation) {
        return sDUITripsViewRepoImpl.combineResults(sDUITripsView, eGResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String userId() {
        String expediaUserId = this.userState.getExpediaUserId();
        return expediaUserId == null ? "" : expediaUserId;
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> acceptInvite(@NotNull String inviteId, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        final InterfaceC5604i<C46469e<AcceptInviteMutation.Data>> interfaceC5604iAcceptInvite = this.remoteDataSource.acceptInvite(inviteId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2 */
            public static final class C123402<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123402.this.emit(null, this);
                    }
                }

                public C123402(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1.C123402.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1.C123402.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r13)
                        goto L8e
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.ResultKt.m122984b(r13)
                        aw3.j r13 = r11.$this_unsafeFlow
                        ma.e r12 = (ma.C46469e) r12
                        D extends ma.u0$a r2 = r12.data
                        wg.a$c r2 = (p703wg.AcceptInviteMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.a$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.a$a r2 = r2.getAcceptInvite()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r11 = r11.this$0
                        java.util.List<ma.h0> r5 = r12.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r12.exception
                        java.util.Map<java.lang.String, java.lang.Object> r12 = r12.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r11 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r6 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r5)
                    L64:
                        r11.<init>(r4, r6)
                        goto L85
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r11)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r12 = r5.create(r2, r12)
                        xv3.o0 r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r11)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$lambda$20$$inlined$handleResponse$1 r8 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$lambda$20$$inlined$handleResponse$1
                        r8.<init>(r12, r4)
                        r9 = 3
                        r10 = 0
                        r6 = 0
                        r7 = 0
                        xv3.C84078i.m264603d(r5, r6, r7, r8, r9, r10)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r11 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r11.<init>(r12)
                    L85:
                        r0.label = r3
                        java.lang.Object r11 = r13.emit(r11, r0)
                        if (r11 != r1) goto L8e
                        return r1
                    L8e:
                        kotlin.Unit r11 = kotlin.Unit.f159932a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$acceptInvite$$inlined$map$1.C123402.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iAcceptInvite.collect(new C123402(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> cancelActivity(@NotNull String tripViewId, @NotNull final String tripItemId, @NotNull List<String> orderLineNumbers, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        final InterfaceC5604i<C46469e<CancelActivityMutation.Data>> interfaceC5604iCancelActivity = this.remoteDataSource.cancelActivity(tripViewId, tripItemId, orderLineNumbers, orderNumber);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2 */
            public static final class C123422<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123422.this.emit(null, this);
                    }
                }

                public C123422(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1.C123422.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1.C123422.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L77
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.b$c r2 = (p703wg.CancelActivityMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.b$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.b$a r2 = r2.getCancelActivity()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L6e
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r5.this$0
                        java.util.Map<java.lang.String, java.lang.Object> r6 = r6.extensions
                        java.lang.String r5 = r5.$tripItemId$inlined
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseCancelMutationResponse(r4, r2, r6, r5)
                    L6e:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L77
                        return r1
                    L77:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelActivity$$inlined$map$1.C123422.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCancelActivity.collect(new C123422(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> cancelCar(@NotNull String tripViewId, @NotNull final String tripItemId, @NotNull List<String> orderLineNumbers) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        final InterfaceC5604i<C46469e<CancelCarMutation.Data>> interfaceC5604iCancelCar = this.remoteDataSource.cancelCar(tripViewId, tripItemId, orderLineNumbers);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2 */
            public static final class C123432<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123432.this.emit(null, this);
                    }
                }

                public C123432(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1.C123432.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1.C123432.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L77
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.c$c r2 = (p703wg.CancelCarMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.c$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.c$a r2 = r2.getCancelCar()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L6e
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r5.this$0
                        java.util.Map<java.lang.String, java.lang.Object> r6 = r6.extensions
                        java.lang.String r5 = r5.$tripItemId$inlined
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseCancelMutationResponse(r4, r2, r6, r5)
                    L6e:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L77
                        return r1
                    L77:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelCar$$inlined$map$1.C123432.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCancelCar.collect(new C123432(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> cancelInsurance(@NotNull String tripViewId, @NotNull final String tripItemId, @NotNull String orderLineNumber) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        final InterfaceC5604i<C46469e<CancelInsuranceMutation.Data>> interfaceC5604iCancelInsurance = this.remoteDataSource.cancelInsurance(tripViewId, tripItemId, orderLineNumber);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2 */
            public static final class C123442<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripItemId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123442.this.emit(null, this);
                    }
                }

                public C123442(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemId$inlined = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1.C123442.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1.C123442.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L77
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.d$c r2 = (p703wg.CancelInsuranceMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.d$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.d$a r2 = r2.getCancelInsurance()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L6e
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r5.this$0
                        java.util.Map<java.lang.String, java.lang.Object> r6 = r6.extensions
                        java.lang.String r5 = r5.$tripItemId$inlined
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseCancelMutationResponse(r4, r2, r6, r5)
                    L6e:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L77
                        return r1
                    L77:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelInsurance$$inlined$map$1.C123442.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCancelInsurance.collect(new C123442(interfaceC5606j, this, tripItemId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsSideEffect>> cancelTripItem(@NotNull String cancellationType, @NotNull TripItemInput item, @NotNull TripsCancellationAttributesInput cancellationAttributes) {
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        TripsRemoteDataSource tripsRemoteDataSource = this.remoteDataSource;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        final InterfaceC5604i<C46469e<TripCancelMutation.Data>> interfaceC5604iCancelTripItem = tripsRemoteDataSource.cancelTripItem(cancellationType, new TripItemInput(companion.m146517a(), companion.m146517a(), item.m151758c(), item.getTripItemId(), item.getTripViewId(), null, 32, null), cancellationAttributes);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsSideEffect>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2 */
            public static final class C123452<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123452.this.emit(null, this);
                    }
                }

                public C123452(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1.C123452.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1.C123452.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L5f
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r5 = r5.data
                        wg.b0$c r5 = (p703wg.TripCancelMutation.Data) r5
                        if (r5 == 0) goto L4f
                        wg.b0$d r5 = r5.getTrip()
                        if (r5 == 0) goto L4f
                        wg.b0$a r5 = r5.getCancel()
                        if (r5 == 0) goto L4f
                        yg.j0 r5 = r5.getTripsViewCancel()
                        goto L50
                    L4f:
                        r5 = 0
                    L50:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r4 = r4.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r4 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseCancelTripItemMutationResponse(r4, r5)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L5f
                        return r1
                    L5f:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$cancelTripItem$$inlined$map$1.C123452.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsSideEffect>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCancelTripItem.collect(new C123452(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<TripsCreateInviteResponse>> createInviteTrip(@NotNull String tripId, String filter, @NotNull AbstractC46506w0<? extends zl2> location) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(location, "location");
        return fetchCreateInviteTrip(tripId, filter, location);
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> createTrip(@NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        final InterfaceC5604i<C46469e<CreateTripMutation.Data>> interfaceC5604iCreateTrip = this.remoteDataSource.createTrip(inputs);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$createTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$createTrip$$inlined$map$1$2 */
            public static final class C123462<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$createTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 52, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$createTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123462.this.emit(null, this);
                    }
                }

                public C123462(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Code restructure failed: missing block: B:42:0x00f4, code lost:
                
                    if (r14.emit(r13, r0) != r1) goto L44;
                 */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        Method dump skipped, instructions count: 250
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$createTrip$$inlined$map$1.C123462.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iCreateTrip.collect(new C123462(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> deleteTrip(@NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        final InterfaceC5604i<C46469e<DeleteTripMutation.Data>> interfaceC5604iDeleteTrip = this.remoteDataSource.deleteTrip(tripViewId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2 */
            public static final class C123482<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123482.this.emit(null, this);
                    }
                }

                public C123482(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
                
                    if (r13.emit(r12, r0) == r1) goto L38;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1.C123482.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1.C123482.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        r4 = 2
                        r5 = 0
                        if (r2 == 0) goto L46
                        if (r2 == r3) goto L36
                        if (r2 != r4) goto L2e
                        kotlin.ResultKt.m122984b(r14)
                        goto Lc5
                    L2e:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L36:
                        java.lang.Object r12 = r0.L$2
                        ma.e r12 = (ma.C46469e) r12
                        java.lang.Object r13 = r0.L$1
                        aw3.j r13 = (aw3.InterfaceC5606j) r13
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1.C123482) r2
                        kotlin.ResultKt.m122984b(r14)
                        goto L69
                    L46:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r12.this$0
                        java.lang.String r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r2)
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTrips$default(r2, r6, r5, r4, r5)
                        r0.L$0 = r12
                        r0.L$1 = r14
                        r0.L$2 = r13
                        r0.label = r3
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L66
                        goto Lc4
                    L66:
                        r2 = r12
                        r12 = r13
                        r13 = r14
                    L69:
                        D extends ma.u0$a r14 = r12.data
                        wg.h$b r14 = (p703wg.DeleteTripMutation.Data) r14
                        if (r14 == 0) goto L80
                        wg.h$d r14 = r14.getTrip()
                        if (r14 == 0) goto L80
                        wg.h$c r14 = r14.getDeleteTrip()
                        if (r14 == 0) goto L80
                        s30.ip r14 = r14.getTripsView()
                        goto L81
                    L80:
                        r14 = r5
                    L81:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r2.this$0
                        java.util.List<ma.h0> r3 = r12.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r12.exception
                        java.util.Map<java.lang.String, java.lang.Object> r12 = r12.extensions
                        if (r14 != 0) goto L98
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r6 == 0) goto L90
                        goto L94
                    L90:
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r3)
                    L94:
                        r12.<init>(r5, r6)
                        goto Lb6
                    L98:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r3 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r2)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r12 = r3.create(r14, r12)
                        xv3.o0 r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r2)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$lambda$18$$inlined$handleResponse$1 r9 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$lambda$18$$inlined$handleResponse$1
                        r9.<init>(r12, r5)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        xv3.C84078i.m264603d(r6, r7, r8, r9, r10, r11)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r14 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r14.<init>(r12)
                        r12 = r14
                    Lb6:
                        r0.L$0 = r5
                        r0.L$1 = r5
                        r0.L$2 = r5
                        r0.label = r4
                        java.lang.Object r12 = r13.emit(r12, r0)
                        if (r12 != r1) goto Lc5
                    Lc4:
                        return r1
                    Lc5:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$deleteTrip$$inlined$map$1.C123482.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iDeleteTrip.collect(new C123482(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> editTrip(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return fetchEditTrip(tripViewId, filter);
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> filteredTrips(@NotNull String filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        String strUserId = userId();
        return C5608k.m25660K(this.offlineDataSource.filteredTrips(strUserId, filter), fetchFilteredTrips(strUserId, filter), new C123951(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> findItineraryNumber(List<GraphQLPairInput> inputs, @NotNull String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        final InterfaceC5604i<C46469e<FindItineraryNumberQuery.Data>> interfaceC5604iFindItineraryNumber = this.remoteDataSource.findItineraryNumber(inputs, viewType);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2 */
            public static final class C123752<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123752.this.emit(null, this);
                    }
                }

                public C123752(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1.C123752.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1.C123752.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.k$b r2 = (p703wg.FindItineraryNumberQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.k$d r2 = r2.getTrips()
                        if (r2 == 0) goto L50
                        wg.k$c r2 = r2.getFindItineraryNumber()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L76
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        java.util.Map<java.lang.String, java.lang.Object> r6 = r6.extensions
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.create(r2, r6)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L76:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L7f
                        return r1
                    L7f:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$findItineraryNumber$$inlined$map$1.C123752.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iFindItineraryNumber.collect(new C123752(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getTripStatus(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, java.util.List<java.lang.String> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super md0.qm3> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C123961
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$getTripStatus$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C123961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$getTripStatus$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$getTripStatus$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r8)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.bookings.services.trips.TripsRemoteDataSource r4 = r4.remoteDataSource
            r0.label = r3
            java.lang.Object r8 = r4.fetchTripItemDetails(r5, r6, r7, r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            ma.e r8 = (ma.C46469e) r8
            D extends ma.u0$a r4 = r8.data
            wg.c0$b r4 = (p703wg.TripDetailsQuery.Data) r4
            if (r4 == 0) goto L6a
            wg.c0$d r4 = r4.getTrip()
            if (r4 == 0) goto L6a
            wg.c0$c r4 = r4.getItemDetails()
            if (r4 == 0) goto L6a
            s30.ip r4 = r4.getTripsView()
            if (r4 == 0) goto L6a
            s30.ip$e r4 = r4.getHeader()
            if (r4 == 0) goto L6a
            s30.rp r4 = r4.getTripsViewHeader()
            if (r4 == 0) goto L6a
            md0.qm3 r4 = r4.getBookingStatus()
            return r4
        L6a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.getTripStatus(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> inviteToTrip(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return fetchInviteToTrip(tripViewId, filter);
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(this.offlineDataSource.itemEmailItinerary(tripViewId, tripItemId, userId()), fetchItemEmailItinerary(tripViewId, tripItemId, filter), new C124001(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> itemEssentialInfo(@NotNull String essentialInfoItemId, @NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(essentialInfoItemId, "essentialInfoItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(TripsViewOfflineDataSource.DefaultImpls.itemEssentialInfo$default(this.offlineDataSource, essentialInfoItemId, null, 2, null), fetchItemEssentialInfo(essentialInfoItemId, tripItemId, tripItemId), new C124011(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> itemManageGuests(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return C5608k.m25660K(TripsViewOfflineDataSource.DefaultImpls.itemManageGuests$default(this.offlineDataSource, tripViewId, null, 2, null), fetchItemManageGuests(tripViewId, filter), new C124021(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> itemVoucher(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(TripsViewOfflineDataSource.DefaultImpls.itemVoucher$default(this.offlineDataSource, tripItemId, null, 2, null), fetchItemVoucher(tripViewId, tripItemId), new C124031(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> manageBooking(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(TripsViewOfflineDataSource.DefaultImpls.manageBooking$default(this.offlineDataSource, tripItemId, null, 2, null), fetchManageBooking(tripViewId, tripItemId), new C124041(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> moveTripItem(@NotNull TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        return fetchOpenMoveItem(tripItem);
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> moveTripItemToTrip(@NotNull final TripItemInput tripItem, String toTripId, String toTripName, List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        final InterfaceC5604i<C46469e<MoveTripItemToTripMutation.Data>> interfaceC5604iMoveTripItemToTrip = this.remoteDataSource.moveTripItemToTrip(tripItem, toTripId, toTripName, inputs);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2 */
            public static final class C123762<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TripItemInput $tripItem$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123762.this.emit(null, this);
                    }
                }

                public C123762(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, TripItemInput tripItemInput) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItem$inlined = tripItemInput;
                }

                /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
                
                    if (r13.emit(r14, r0) == r1) goto L37;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1.C123762.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1.C123762.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.m122984b(r14)
                        goto Lb4
                    L2d:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L35:
                        java.lang.Object r12 = r0.L$2
                        ma.e r12 = (ma.C46469e) r12
                        java.lang.Object r13 = r0.L$1
                        aw3.j r13 = (aw3.InterfaceC5606j) r13
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1.C123762) r2
                        kotlin.ResultKt.m122984b(r14)
                        goto L73
                    L45:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.lang.String r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r5)
                        md0.ir3 r2 = r12.$tripItem$inlined
                        java.lang.String r7 = r2.getTripViewId()
                        r10 = 12
                        r11 = 0
                        r8 = 0
                        r9 = 0
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTripOverview$default(r5, r6, r7, r8, r9, r10, r11)
                        r0.L$0 = r12
                        r0.L$1 = r14
                        r0.L$2 = r13
                        r0.label = r4
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L70
                        goto Lb3
                    L70:
                        r2 = r12
                        r12 = r13
                        r13 = r14
                    L73:
                        D extends ma.u0$a r14 = r12.data
                        wg.t$b r14 = (p703wg.MoveTripItemToTripMutation.Data) r14
                        r4 = 0
                        if (r14 == 0) goto L8b
                        wg.t$d r14 = r14.getTrip()
                        if (r14 == 0) goto L8b
                        wg.t$c r14 = r14.getMoveTripItem()
                        if (r14 == 0) goto L8b
                        s30.ip r14 = r14.getTripsView()
                        goto L8c
                    L8b:
                        r14 = r4
                    L8c:
                        if (r14 != 0) goto L9f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r14 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r12.exception
                        if (r2 == 0) goto L95
                        goto L9b
                    L95:
                        java.util.List<ma.h0> r12 = r12.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r12)
                    L9b:
                        r14.<init>(r4, r2)
                        goto La5
                    L9f:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r2.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r14 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseMoveTripItemResponse(r12, r14)
                    La5:
                        r0.L$0 = r4
                        r0.L$1 = r4
                        r0.L$2 = r4
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r14, r0)
                        if (r12 != r1) goto Lb4
                    Lb3:
                        return r1
                    Lb4:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$moveTripItemToTrip$$inlined$map$1.C123762.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iMoveTripItemToTrip.collect(new C123762(interfaceC5606j, this, tripItem), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> pendingInvite(@NotNull String inviteId) {
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        return fetchPendingInvite(inviteId);
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> pricingAndRewards(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(TripsViewOfflineDataSource.DefaultImpls.pricingAndRewards$default(this.offlineDataSource, tripItemId, null, 2, null), fetchPricingAndRewards(tripViewId, tripItemId), new C124061(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<PrepareChangeCheckoutMutation.Data>> reservationBreakfastUpgrade(@NotNull String tripId, @NotNull AbstractC46506w0<? extends List<PrepareChangeCheckoutOptionInput>> options, @NotNull AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        final InterfaceC5604i<C46469e<PrepareChangeCheckoutMutation.Data>> interfaceC5604iReservationBreakfastUpgrade = this.remoteDataSource.reservationBreakfastUpgrade(tripId, options, lodgingInput);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends PrepareChangeCheckoutMutation.Data>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2 */
            public static final class C123772<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123772.this.emit(null, this);
                    }
                }

                public C123772(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1.C123772.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1.C123772.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L60
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        ma.e r5 = (ma.C46469e) r5
                        D extends ma.u0$a r6 = r5.data
                        if (r6 != 0) goto L4e
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r5.exception
                        if (r2 == 0) goto L43
                        goto L49
                    L43:
                        java.util.List<ma.h0> r5 = r5.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r5)
                    L49:
                        r5 = 0
                        r6.<init>(r5, r2)
                        goto L57
                    L4e:
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        kotlin.jvm.internal.Intrinsics.m123812g(r6)
                        r5.<init>(r6)
                        r6 = r5
                    L57:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r6, r0)
                        if (r4 != r1) goto L60
                        return r1
                    L60:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$reservationBreakfastUpgrade$$inlined$map$1.C123772.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends PrepareChangeCheckoutMutation.Data>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iReservationBreakfastUpgrade.collect(new C123772(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> saveItemToTrip(@NotNull TripsPlanInput itemInput, @NotNull List<GraphQLPairInput> newTripInputs, String tripId) {
        Intrinsics.checkNotNullParameter(itemInput, "itemInput");
        Intrinsics.checkNotNullParameter(newTripInputs, "newTripInputs");
        final InterfaceC5604i<C46469e<SaveItemToTripMutation.Data>> interfaceC5604iSaveItemToTrip = this.remoteDataSource.saveItemToTrip(itemInput, newTripInputs, tripId);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2 */
            public static final class C123782<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123782.this.emit(null, this);
                    }
                }

                public C123782(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1.C123782.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1.C123782.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r13)
                        goto L8e
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.ResultKt.m122984b(r13)
                        aw3.j r13 = r11.$this_unsafeFlow
                        ma.e r12 = (ma.C46469e) r12
                        D extends ma.u0$a r2 = r12.data
                        o30.c$b r2 = (o30.SaveItemToTripMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        o30.c$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        o30.c$c r2 = r2.getSaveItemToTrip()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r11 = r11.this$0
                        java.util.List<ma.h0> r5 = r12.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r12.exception
                        java.util.Map<java.lang.String, java.lang.Object> r12 = r12.extensions
                        if (r2 != 0) goto L68
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r11 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r6 == 0) goto L60
                        goto L64
                    L60:
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r5)
                    L64:
                        r11.<init>(r4, r6)
                        goto L85
                    L68:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r11)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r12 = r5.create(r2, r12)
                        xv3.o0 r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r11)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$lambda$13$$inlined$handleResponse$1 r8 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$lambda$13$$inlined$handleResponse$1
                        r8.<init>(r12, r4)
                        r9 = 3
                        r10 = 0
                        r6 = 0
                        r7 = 0
                        xv3.C84078i.m264603d(r5, r6, r7, r8, r9, r10)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r11 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r11.<init>(r12)
                    L85:
                        r0.label = r3
                        java.lang.Object r11 = r13.emit(r11, r0)
                        if (r11 != r1) goto L8e
                        return r1
                    L8e:
                        kotlin.Unit r11 = kotlin.Unit.f159932a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$saveItemToTrip$$inlined$map$1.C123782.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iSaveItemToTrip.collect(new C123782(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> searchBooking(List<GraphQLPairInput> inputs, @NotNull String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        final InterfaceC5604i<C46469e<SearchBookingQuery.Data>> interfaceC5604iSearchBooking = this.remoteDataSource.searchBooking(inputs, viewType);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2 */
            public static final class C123802<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123802.this.emit(null, this);
                    }
                }

                public C123802(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1.C123802.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1.C123802.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.y$b r2 = (p703wg.SearchBookingQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.y$d r2 = r2.getTrips()
                        if (r2 == 0) goto L50
                        wg.y$c r2 = r2.getSearchBooking()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L76
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r5)
                        java.util.Map<java.lang.String, java.lang.Object> r6 = r6.extensions
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.create(r2, r6)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L76:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L7f
                        return r1
                    L7f:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$searchBooking$$inlined$map$1.C123802.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iSearchBooking.collect(new C123802(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> sendInviteToTrip(@NotNull final String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        final InterfaceC5604i<C46469e<SendInviteToTripMutation.Data>> interfaceC5604iSendInviteToTrip = this.remoteDataSource.sendInviteToTrip(tripViewId, filter, inputs);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2 */
            public static final class C123812<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripViewId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123812.this.emit(null, this);
                    }
                }

                public C123812(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripViewId$inlined = str;
                }

                /* JADX WARN: Code restructure failed: missing block: B:36:0x00ad, code lost:
                
                    if (r13.emit(r14, r0) == r1) goto L37;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1.C123812.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1.C123812.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.m122984b(r14)
                        goto Lb0
                    L2d:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L35:
                        java.lang.Object r12 = r0.L$2
                        ma.e r12 = (ma.C46469e) r12
                        java.lang.Object r13 = r0.L$1
                        aw3.j r13 = (aw3.InterfaceC5606j) r13
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1.C123812) r2
                        kotlin.ResultKt.m122984b(r14)
                        goto L6f
                    L45:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.lang.String r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r5)
                        java.lang.String r7 = r12.$tripViewId$inlined
                        r10 = 12
                        r11 = 0
                        r8 = 0
                        r9 = 0
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTripOverview$default(r5, r6, r7, r8, r9, r10, r11)
                        r0.L$0 = r12
                        r0.L$1 = r14
                        r0.L$2 = r13
                        r0.label = r4
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L6c
                        goto Laf
                    L6c:
                        r2 = r12
                        r12 = r13
                        r13 = r14
                    L6f:
                        D extends ma.u0$a r14 = r12.data
                        wg.z$b r14 = (p703wg.SendInviteToTripMutation.Data) r14
                        r4 = 0
                        if (r14 == 0) goto L87
                        wg.z$d r14 = r14.getTrip()
                        if (r14 == 0) goto L87
                        wg.z$c r14 = r14.getSendInvite()
                        if (r14 == 0) goto L87
                        s30.ip r14 = r14.getTripsView()
                        goto L88
                    L87:
                        r14 = r4
                    L88:
                        if (r14 != 0) goto L9b
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r14 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r12.exception
                        if (r2 == 0) goto L91
                        goto L97
                    L91:
                        java.util.List<ma.h0> r12 = r12.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r12)
                    L97:
                        r14.<init>(r4, r2)
                        goto La1
                    L9b:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r2.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r14 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseInviteToTripResponse(r12, r14)
                    La1:
                        r0.L$0 = r4
                        r0.L$1 = r4
                        r0.L$2 = r4
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r14, r0)
                        if (r12 != r1) goto Lb0
                    Laf:
                        return r1
                    Lb0:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendInviteToTrip$$inlined$map$1.C123812.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iSendInviteToTrip.collect(new C123812(interfaceC5606j, this, tripViewId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> sendItineraryEmail(@NotNull String tripViewId, @NotNull String tripItemId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        final InterfaceC5604i<C46469e<SendItineraryEmailMutation.Data>> interfaceC5604iSendItineraryEmail = this.remoteDataSource.sendItineraryEmail(tripViewId, tripItemId, filter, inputs);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2 */
            public static final class C123822<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123822.this.emit(null, this);
                    }
                }

                public C123822(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1.C123822.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1.C123822.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L73
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wg.a0$b r2 = (p703wg.SendItineraryEmailMutation.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        wg.a0$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        wg.a0$c r2 = r2.getSendItineraryEmail()
                        if (r2 == 0) goto L50
                        s30.ip r2 = r2.getTripsView()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L6a
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseSendItineraryEmailResponse(r5, r2)
                    L6a:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L73
                        return r1
                    L73:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$sendItineraryEmail$$inlined$map$1.C123822.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iSendItineraryEmail.collect(new C123822(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object syncItemEssentialInfo(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C124071
            if (r0 == 0) goto L13
            r0 = r11
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C124071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r7 = r0.L$2
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r7 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl) r7
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$0
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r9 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl) r9
            kotlin.ResultKt.m122984b(r11)     // Catch: java.lang.Throwable -> L35
            goto L58
        L35:
            r0 = move-exception
            r7 = r0
            goto Lb5
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            kotlin.ResultKt.m122984b(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lb1
            com.expedia.bookings.services.trips.TripsRemoteDataSource r11 = r7.remoteDataSource     // Catch: java.lang.Throwable -> Lb1
            r0.L$0 = r7     // Catch: java.lang.Throwable -> Lb1
            r0.L$1 = r8     // Catch: java.lang.Throwable -> Lb1
            r0.L$2 = r7     // Catch: java.lang.Throwable -> Lb1
            r0.label = r3     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r11 = r11.fetchItemEssentialInfo(r8, r9, r10, r0)     // Catch: java.lang.Throwable -> Lb1
            if (r11 != r1) goto L57
            return r1
        L57:
            r9 = r7
        L58:
            ma.e r11 = (ma.C46469e) r11     // Catch: java.lang.Throwable -> L35
            D extends ma.u0$a r10 = r11.data     // Catch: java.lang.Throwable -> L35
            wg.n$b r10 = (p703wg.ItemEssentialInfoQuery.Data) r10     // Catch: java.lang.Throwable -> L35
            r0 = 0
            if (r10 == 0) goto L72
            wg.n$d r10 = r10.getTrip()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L72
            wg.n$c r10 = r10.getItemEssentialInfo()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L72
            s30.ip r10 = r10.getTripsView()     // Catch: java.lang.Throwable -> L35
            goto L73
        L72:
            r10 = r0
        L73:
            java.util.List<ma.h0> r1 = r11.errors     // Catch: java.lang.Throwable -> L35
            com.apollographql.apollo.exception.ApolloException r2 = r11.exception     // Catch: java.lang.Throwable -> L35
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.extensions     // Catch: java.lang.Throwable -> L35
            if (r10 != 0) goto L88
            com.expedia.bookings.platformfeatures.result.EGResult$Error r8 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L80
            goto L84
        L80:
            java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r1)     // Catch: java.lang.Throwable -> L35
        L84:
            r8.<init>(r0, r2)     // Catch: java.lang.Throwable -> L35
            goto La5
        L88:
            com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r1 = access$getTripsViewFactory$p(r7)     // Catch: java.lang.Throwable -> L35
            com.expedia.bookings.data.sdui.trips.SDUITripsView r10 = r1.create(r10, r11)     // Catch: java.lang.Throwable -> L35
            xv3.o0 r1 = access$getIoScope$p(r7)     // Catch: java.lang.Throwable -> L35
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$lambda$45$$inlined$handleResponse$1 r4 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncItemEssentialInfo$lambda$45$$inlined$handleResponse$1     // Catch: java.lang.Throwable -> L35
            r4.<init>(r10, r0, r7, r8)     // Catch: java.lang.Throwable -> L35
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            xv3.C84078i.m264603d(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L35
            com.expedia.bookings.platformfeatures.result.EGResult$Success r8 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Throwable -> L35
            r8.<init>(r10)     // Catch: java.lang.Throwable -> L35
        La5:
            com.expedia.offline.events.TripsQueryType r10 = com.expedia.offline.events.TripsQueryType.TRIP_ITEM_ESSENTIAL_INFO     // Catch: java.lang.Throwable -> L35
            r7.logResponseStatus(r8, r10)     // Catch: java.lang.Throwable -> L35
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L35
            java.lang.Object r7 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Throwable -> L35
            goto Lbf
        Lb1:
            r0 = move-exception
            r8 = r0
            r9 = r7
            r7 = r8
        Lb5:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.m122983a(r7)
            java.lang.Object r7 = kotlin.Result.m122974b(r7)
        Lbf:
            java.lang.Throwable r7 = kotlin.Result.m122977e(r7)
            if (r7 == 0) goto Lca
            com.expedia.bookings.services.NonFatalLogger r8 = r9.nonFatalLogger
            r8.logException(r7)
        Lca:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.syncItemEssentialInfo(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object syncTripDetails(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, java.util.List<java.lang.String> r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.syncTripDetails(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object syncTrips(java.util.List<java.lang.String> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C124091
            if (r0 == 0) goto L13
            r0 = r11
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.C124091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r9 = r0.L$2
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r9 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl) r9
            java.lang.Object r10 = r0.L$1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r0 = r0.L$0
            r1 = r0
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r1 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl) r1
            kotlin.ResultKt.m122984b(r11)     // Catch: java.lang.Throwable -> L36
            goto L5a
        L36:
            r0 = move-exception
            r9 = r0
            goto Lb7
        L3a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L42:
            kotlin.ResultKt.m122984b(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lb3
            com.expedia.bookings.services.trips.TripsRemoteDataSource r11 = r9.remoteDataSource     // Catch: java.lang.Throwable -> Lb3
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Lb3
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lb3
            r0.L$2 = r9     // Catch: java.lang.Throwable -> Lb3
            r0.label = r3     // Catch: java.lang.Throwable -> Lb3
            r2 = 0
            java.lang.Object r11 = r11.fetchTrips(r2, r0)     // Catch: java.lang.Throwable -> Lb3
            if (r11 != r1) goto L59
            return r1
        L59:
            r1 = r9
        L5a:
            ma.e r11 = (ma.C46469e) r11     // Catch: java.lang.Throwable -> L36
            D extends ma.u0$a r0 = r11.data     // Catch: java.lang.Throwable -> L36
            wg.e0$c r0 = (p703wg.TripsQuery.Data) r0     // Catch: java.lang.Throwable -> L36
            r2 = 0
            if (r0 == 0) goto L74
            wg.e0$d r0 = r0.getTrips()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L74
            wg.e0$b r0 = r0.getCustomer()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L74
            s30.ip r0 = r0.getTripsView()     // Catch: java.lang.Throwable -> L36
            goto L75
        L74:
            r0 = r2
        L75:
            java.util.List<ma.h0> r3 = r11.errors     // Catch: java.lang.Throwable -> L36
            com.apollographql.apollo.exception.ApolloException r4 = r11.exception     // Catch: java.lang.Throwable -> L36
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.extensions     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L8a
            com.expedia.bookings.platformfeatures.result.EGResult$Error r10 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Throwable -> L36
            if (r4 == 0) goto L82
            goto L86
        L82:
            java.io.IOException r4 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r3)     // Catch: java.lang.Throwable -> L36
        L86:
            r10.<init>(r2, r4)     // Catch: java.lang.Throwable -> L36
            goto La7
        L8a:
            com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r3 = access$getTripsViewFactory$p(r9)     // Catch: java.lang.Throwable -> L36
            com.expedia.bookings.data.sdui.trips.SDUITripsView r11 = r3.create(r0, r11)     // Catch: java.lang.Throwable -> L36
            xv3.o0 r3 = access$getIoScope$p(r9)     // Catch: java.lang.Throwable -> L36
            com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$lambda$36$$inlined$handleResponse$1 r6 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTrips$lambda$36$$inlined$handleResponse$1     // Catch: java.lang.Throwable -> L36
            r6.<init>(r11, r2, r9, r10)     // Catch: java.lang.Throwable -> L36
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            xv3.C84078i.m264603d(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L36
            com.expedia.bookings.platformfeatures.result.EGResult$Success r10 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Throwable -> L36
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L36
        La7:
            com.expedia.offline.events.TripsQueryType r11 = com.expedia.offline.events.TripsQueryType.TRIP_OVERVIEW_QUERY     // Catch: java.lang.Throwable -> L36
            r9.logResponseStatus(r10, r11)     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r9 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L36
            java.lang.Object r9 = kotlin.Result.m122974b(r9)     // Catch: java.lang.Throwable -> L36
            goto Lc1
        Lb3:
            r0 = move-exception
            r10 = r0
            r1 = r9
            r9 = r10
        Lb7:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.m122983a(r9)
            java.lang.Object r9 = kotlin.Result.m122974b(r9)
        Lc1:
            java.lang.Throwable r9 = kotlin.Result.m122977e(r9)
            if (r9 == 0) goto Lcc
            com.expedia.bookings.services.NonFatalLogger r10 = r1.nonFatalLogger
            r10.logException(r9)
        Lcc:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.syncTrips(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object syncTripsOverview(@org.jetbrains.annotations.NotNull java.lang.String r19, java.lang.String r20, java.util.List<java.lang.String> r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.syncTripsOverview(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> tripCreation(TripCreationMetadataInput metadata) {
        final InterfaceC5604i<C46469e<CreationQuery.Data>> interfaceC5604iTripCreation = this.remoteDataSource.tripCreation(metadata);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2 */
            public static final class C123872<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123872.this.emit(null, this);
                    }
                }

                public C123872(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1.C123872.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1.C123872.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        o30.b$c r2 = (o30.CreationQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        o30.b$d r2 = r2.getTrip()
                        if (r2 == 0) goto L50
                        o30.b$b r2 = r2.getCreation()
                        if (r2 == 0) goto L50
                        s30.b5 r2 = r2.getTripsComposableDrawer()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L74
                    L64:
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.create(r2)
                        r6.<init>(r5)
                        r5 = r6
                    L74:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L7d
                        return r1
                    L7d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripCreation$$inlined$map$1.C123872.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripCreation.collect(new C123872(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> tripDetails(@NotNull String tripViewId, @NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return C5608k.m25660K(this.offlineDataSource.tripItemDetails(tripItemId, segments), fetchTripItemDetails(tripViewId, tripItemId, segments), new C124111(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> tripOverview(@NotNull String tripViewId, String inviteId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        String strUserId = userId();
        return C5608k.m25660K(this.offlineDataSource.tripOverview(strUserId, tripViewId, segments), fetchTripOverview(strUserId, tripViewId, inviteId, segments), new C124121(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> trips(List<String> segments) {
        String strUserId = userId();
        return C5608k.m25660K(this.offlineDataSource.trips(strUserId, segments), fetchTrips(strUserId, segments), new C124131(this));
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsDrawer>> tripsPlan(@NotNull String itemId, TripsSaveItemAttributesInput attributes, zl2 pageLocation) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        final InterfaceC5604i<C46469e<TripsPlanQuery.Data>> interfaceC5604iTripsPlan = this.remoteDataSource.tripsPlan(itemId, attributes, pageLocation);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsDrawer>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2 */
            public static final class C123882<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123882.this.emit(null, this);
                    }
                }

                public C123882(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1.C123882.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1.C123882.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L7d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        o30.h$b r2 = (o30.TripsPlanQuery.Data) r2
                        r4 = 0
                        if (r2 == 0) goto L50
                        o30.h$d r2 = r2.getTrips()
                        if (r2 == 0) goto L50
                        o30.h$c r2 = r2.getPlan()
                        if (r2 == 0) goto L50
                        s30.b5 r2 = r2.getTripsComposableDrawer()
                        goto L51
                    L50:
                        r2 = r4
                    L51:
                        if (r2 != 0) goto L64
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r6.exception
                        if (r2 == 0) goto L5a
                        goto L60
                    L5a:
                        java.util.List<ma.h0> r6 = r6.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r6)
                    L60:
                        r5.<init>(r4, r2)
                        goto L74
                    L64:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r5.this$0
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsDrawerFactory$p(r5)
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.create(r2)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r6.<init>(r5)
                        r5 = r6
                    L74:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L7d
                        return r1
                    L7d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$tripsPlan$$inlined$map$1.C123882.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsDrawer>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripsPlan.collect(new C123882(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> unsaveItemFromTrip(@NotNull cr3 tripEntity, @NotNull final TripItemInput tripItemInput) {
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(tripItemInput, "tripItemInput");
        final InterfaceC5604i<C46469e<UnsaveItemFromTripMutation.Data>> interfaceC5604iUnsaveItemFromTrip = this.remoteDataSource.unsaveItemFromTrip(tripEntity, tripItemInput);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$unsaveItemFromTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$unsaveItemFromTrip$$inlined$map$1$2 */
            public static final class C123892<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TripItemInput $tripItemInput$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$unsaveItemFromTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$unsaveItemFromTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123892.this.emit(null, this);
                    }
                }

                public C123892(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, TripItemInput tripItemInput) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItemInput$inlined = tripItemInput;
                }

                /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
                
                    if (r13.emit(r12, r0) == r1) goto L38;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        Method dump skipped, instructions count: 211
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$unsaveItemFromTrip$$inlined$map$1.C123892.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iUnsaveItemFromTrip.collect(new C123892(interfaceC5606j, this, tripItemInput), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUITripsView>> updateEditTrip(@NotNull final String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        final InterfaceC5604i<C46469e<SaveEditTripMutation.Data>> interfaceC5604iUpdateEditTrip = this.remoteDataSource.updateEditTrip(tripViewId, filter, inputs);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUITripsView>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2 */
            public static final class C123912<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ String $tripViewId$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123912.this.emit(null, this);
                    }
                }

                public C123912(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripViewId$inlined = str;
                }

                /* JADX WARN: Code restructure failed: missing block: B:37:0x00c9, code lost:
                
                    if (r13.emit(r12, r0) == r1) goto L38;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1.C123912.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1.C123912.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.m122984b(r14)
                        goto Lcc
                    L2d:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L35:
                        java.lang.Object r12 = r0.L$2
                        ma.e r12 = (ma.C46469e) r12
                        java.lang.Object r13 = r0.L$1
                        aw3.j r13 = (aw3.InterfaceC5606j) r13
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1.C123912) r2
                        kotlin.ResultKt.m122984b(r14)
                        goto L6f
                    L45:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.lang.String r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r5)
                        java.lang.String r7 = r12.$tripViewId$inlined
                        r10 = 12
                        r11 = 0
                        r8 = 0
                        r9 = 0
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTripOverview$default(r5, r6, r7, r8, r9, r10, r11)
                        r0.L$0 = r12
                        r0.L$1 = r14
                        r0.L$2 = r13
                        r0.label = r4
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L6c
                        goto Lcb
                    L6c:
                        r2 = r12
                        r12 = r13
                        r13 = r14
                    L6f:
                        D extends ma.u0$a r14 = r12.data
                        wg.x$b r14 = (p703wg.SaveEditTripMutation.Data) r14
                        r4 = 0
                        if (r14 == 0) goto L87
                        wg.x$d r14 = r14.getTrip()
                        if (r14 == 0) goto L87
                        wg.x$c r14 = r14.getEditTrip()
                        if (r14 == 0) goto L87
                        s30.ip r14 = r14.getTripsView()
                        goto L88
                    L87:
                        r14 = r4
                    L88:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r2.this$0
                        java.util.List<ma.h0> r5 = r12.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r12.exception
                        java.util.Map<java.lang.String, java.lang.Object> r12 = r12.extensions
                        if (r14 != 0) goto L9f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r12 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        if (r6 == 0) goto L97
                        goto L9b
                    L97:
                        java.io.IOException r6 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r5)
                    L9b:
                        r12.<init>(r4, r6)
                        goto Lbd
                    L9f:
                        com.expedia.bookings.data.sdui.trips.SDUITripsViewFactory r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getTripsViewFactory$p(r2)
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r12 = r5.create(r14, r12)
                        xv3.o0 r5 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getIoScope$p(r2)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$lambda$29$$inlined$handleResponse$1 r8 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$lambda$29$$inlined$handleResponse$1
                        r8.<init>(r12, r4)
                        r9 = 3
                        r10 = 0
                        r6 = 0
                        r7 = 0
                        xv3.C84078i.m264603d(r5, r6, r7, r8, r9, r10)
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r14 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                        r14.<init>(r12)
                        r12 = r14
                    Lbd:
                        r0.L$0 = r4
                        r0.L$1 = r4
                        r0.L$2 = r4
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r12, r0)
                        if (r12 != r1) goto Lcc
                    Lcb:
                        return r1
                    Lcc:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateEditTrip$$inlined$map$1.C123912.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUITripsView>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iUpdateEditTrip.collect(new C123912(interfaceC5606j, this, tripViewId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<SDUIToast>> updateItemDates(@NotNull DateRangeInput dateRange, @NotNull cr3 tripEntity, @NotNull final TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        final InterfaceC5604i<C46469e<UpdateItemDatesMutation.Data>> interfaceC5604iUpdateItemDates = this.remoteDataSource.updateItemDates(dateRange, tripEntity, tripItem);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends SDUIToast>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2 */
            public static final class C123932<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TripItemInput $tripItem$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {52, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123932.this.emit(null, this);
                    }
                }

                public C123932(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, TripItemInput tripItemInput) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItem$inlined = tripItemInput;
                }

                /* JADX WARN: Code restructure failed: missing block: B:36:0x00bc, code lost:
                
                    if (r14.emit(r15, r0) == r1) goto L37;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1.C123932.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r15
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1.C123932.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2$1
                        r0.<init>(r15)
                    L18:
                        java.lang.Object r15 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.m122984b(r15)
                        goto Lbf
                    L2d:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r14)
                        throw r13
                    L35:
                        java.lang.Object r13 = r0.L$2
                        ma.e r13 = (ma.C46469e) r13
                        java.lang.Object r14 = r0.L$1
                        aw3.j r14 = (aw3.InterfaceC5606j) r14
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1.C123932) r2
                        kotlin.ResultKt.m122984b(r15)
                        goto L7e
                    L45:
                        kotlin.ResultKt.m122984b(r15)
                        aw3.j r15 = r13.$this_unsafeFlow
                        ma.e r14 = (ma.C46469e) r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r2 = r13.this$0
                        o33.g r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$getEgItemCache$p(r2)
                        md0.ir3 r5 = r13.$tripItem$inlined
                        r2.remove(r5)
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r6 = r13.this$0
                        java.lang.String r7 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r6)
                        md0.ir3 r2 = r13.$tripItem$inlined
                        java.lang.String r8 = r2.getTripViewId()
                        r11 = 12
                        r12 = 0
                        r9 = 0
                        r10 = 0
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTripOverview$default(r6, r7, r8, r9, r10, r11, r12)
                        r0.L$0 = r13
                        r0.L$1 = r15
                        r0.L$2 = r14
                        r0.label = r4
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L7b
                        goto Lbe
                    L7b:
                        r2 = r13
                        r13 = r14
                        r14 = r15
                    L7e:
                        D extends ma.u0$a r15 = r13.data
                        wg.f0$b r15 = (p703wg.UpdateItemDatesMutation.Data) r15
                        r4 = 0
                        if (r15 == 0) goto L96
                        wg.f0$c r15 = r15.getTrip()
                        if (r15 == 0) goto L96
                        wg.f0$d r15 = r15.getUpdateItemDates()
                        if (r15 == 0) goto L96
                        s30.ip r15 = r15.getTripsView()
                        goto L97
                    L96:
                        r15 = r4
                    L97:
                        if (r15 != 0) goto Laa
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r15 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r13.exception
                        if (r2 == 0) goto La0
                        goto La6
                    La0:
                        java.util.List<ma.h0> r13 = r13.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r13)
                    La6:
                        r15.<init>(r4, r2)
                        goto Lb0
                    Laa:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r13 = r2.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r15 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseUpdateItemDatesResponse(r13, r15)
                    Lb0:
                        r0.L$0 = r4
                        r0.L$1 = r4
                        r0.L$2 = r4
                        r0.label = r3
                        java.lang.Object r13 = r14.emit(r15, r0)
                        if (r13 != r1) goto Lbf
                    Lbe:
                        return r1
                    Lbf:
                        kotlin.Unit r13 = kotlin.Unit.f159932a
                        return r13
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemDates$$inlined$map$1.C123932.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends SDUIToast>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iUpdateItemDates.collect(new C123932(interfaceC5606j, this, tripItem), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.repo.SDUITripsViewRepo
    @NotNull
    public InterfaceC5604i<EGResult<PriceAlertActionData>> updateItemPriceAlertStatus(@NotNull e24 alertStatus, @NotNull final TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(alertStatus, "alertStatus");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        final InterfaceC5604i<C46469e<UpdateItemPriceAlertStatusMutation.Data>> interfaceC5604iUpdateItemPriceAlertStatus = this.remoteDataSource.updateItemPriceAlertStatus(alertStatus, tripItem);
        return handleLoadingAndError(new InterfaceC5604i<EGResult<? extends PriceAlertActionData>>() { // from class: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2 */
            public static final class C123942<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ TripItemInput $tripItem$inlined;
                final /* synthetic */ SDUITripsViewRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2", m123675f = "SDUITripsViewRepo.kt", m123676l = {51, 50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C123942.this.emit(null, this);
                    }
                }

                public C123942(InterfaceC5606j interfaceC5606j, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, TripItemInput tripItemInput) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = sDUITripsViewRepoImpl;
                    this.$tripItem$inlined = tripItemInput;
                }

                /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
                
                    if (r13.emit(r14, r0) == r1) goto L37;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1.C123942.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1.C123942.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.m122984b(r14)
                        goto Lb4
                    L2d:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L35:
                        java.lang.Object r12 = r0.L$2
                        ma.e r12 = (ma.C46469e) r12
                        java.lang.Object r13 = r0.L$1
                        aw3.j r13 = (aw3.InterfaceC5606j) r13
                        java.lang.Object r2 = r0.L$0
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1$2 r2 = (com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1.C123942) r2
                        kotlin.ResultKt.m122984b(r14)
                        goto L73
                    L45:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        ma.e r13 = (ma.C46469e) r13
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r5 = r12.this$0
                        java.lang.String r6 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$userId(r5)
                        md0.ir3 r2 = r12.$tripItem$inlined
                        java.lang.String r7 = r2.getTripViewId()
                        r10 = 12
                        r11 = 0
                        r8 = 0
                        r9 = 0
                        aw3.i r2 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.fetchTripOverview$default(r5, r6, r7, r8, r9, r10, r11)
                        r0.L$0 = r12
                        r0.L$1 = r14
                        r0.L$2 = r13
                        r0.label = r4
                        java.lang.Object r2 = aw3.C5608k.m25694j(r2, r0)
                        if (r2 != r1) goto L70
                        goto Lb3
                    L70:
                        r2 = r12
                        r12 = r13
                        r13 = r14
                    L73:
                        D extends ma.u0$a r14 = r12.data
                        wg.g0$b r14 = (p703wg.UpdateItemPriceAlertStatusMutation.Data) r14
                        r4 = 0
                        if (r14 == 0) goto L8b
                        wg.g0$c r14 = r14.getTrip()
                        if (r14 == 0) goto L8b
                        wg.g0$d r14 = r14.getUpdateItemPriceAlertStatus()
                        if (r14 == 0) goto L8b
                        yg.p r14 = r14.getTripsMutationResponse()
                        goto L8c
                    L8b:
                        r14 = r4
                    L8c:
                        if (r14 != 0) goto L9f
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r14 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                        com.apollographql.apollo.exception.ApolloException r2 = r12.exception
                        if (r2 == 0) goto L95
                        goto L9b
                    L95:
                        java.util.List<ma.h0> r12 = r12.errors
                        java.io.IOException r2 = com.expedia.bookings.extensions.ApolloExtensionsKt.toIOException(r12)
                    L9b:
                        r14.<init>(r4, r2)
                        goto La5
                    L9f:
                        com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl r12 = r2.this$0
                        com.expedia.bookings.platformfeatures.result.EGResult r14 = com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl.access$parseUpdateItemItemPriceAlertStatusResponse(r12, r14)
                    La5:
                        r0.L$0 = r4
                        r0.L$1 = r4
                        r0.L$2 = r4
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r14, r0)
                        if (r12 != r1) goto Lb4
                    Lb3:
                        return r1
                    Lb4:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$updateItemPriceAlertStatus$$inlined$map$1.C123942.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends PriceAlertActionData>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iUpdateItemPriceAlertStatus.collect(new C123942(interfaceC5606j, this, tripItem), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }
}
