package com.expedia.bookings.services.trips;

import aw3.InterfaceC5604i;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DateRangeInput;
import md0.EssentialInfoItemInput;
import md0.GraphQLPairInput;
import md0.LodgingPrepareChangeCheckoutInput;
import md0.PrepareChangeCheckoutOptionInput;
import md0.TripCreationMetadataInput;
import md0.TripInviteInput;
import md0.TripItemInput;
import md0.TripOverviewInput;
import md0.TripsCancellationAttributesInput;
import md0.TripsFilterInput;
import md0.TripsPlanInput;
import md0.TripsSaveItemAttributesInput;
import md0.a14;
import md0.cr3;
import md0.e24;
import md0.it3;
import md0.l34;
import md0.lv3;
import md0.mt0;
import md0.zl2;
import na.HttpHeader;
import o30.CreationQuery;
import o30.SaveItemToTripMutation;
import o30.TripsAttachSavingsQuery;
import o30.TripsPlanQuery;
import o30.UnsaveItemFromTripMutation;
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

/* compiled from: TripsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0014\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\r\u0010\u0015J3\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0014\"\b\b\u0000\u0010\u000b*\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000e0\u00142\u0006\u0010#\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&J=\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b*\u0010+J;\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010+J+\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b0\u00101J+\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b3\u00101J9\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b6\u0010+J3\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001eH\u0016¢\u0006\u0004\b9\u0010:JC\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010;\u001a\u00020\u001eH\u0016¢\u0006\u0004\b=\u0010>J+\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b@\u00101J3\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u000e0\u00142\u0006\u0010A\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\bC\u0010:J-\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bE\u00101J7\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0\u000e0\u00142\u0006\u0010F\u001a\u00020\u001e2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bL\u0010MJ;\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u000e0\u00142\u0006\u0010O\u001a\u00020N2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\u001d2\b\u0010R\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bT\u0010UJ+\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0\u000e0\u00142\u0006\u0010W\u001a\u00020V2\u0006\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\b[\u0010\\J-\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b^\u00101J-\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b`\u00101J5\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bb\u0010:J;\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020P0\u001dH\u0016¢\u0006\u0004\be\u0010+J;\u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020P0\u001dH\u0016¢\u0006\u0004\bg\u0010+J%\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020j0\u000e0\u00142\b\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0\u000e0\u00142\f\u0010c\u001a\b\u0012\u0004\u0012\u00020P0\u001dH\u0016¢\u0006\u0004\bn\u0010oJ=\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0\u000e0\u00142\u0006\u0010R\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u000e\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0pH\u0016¢\u0006\u0004\bs\u0010tJ#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0\u000e0\u00142\u0006\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\bv\u0010&J#\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0\u000e0\u00142\u0006\u0010w\u001a\u00020XH\u0016¢\u0006\u0004\by\u0010zJ#\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0\u000e0\u00142\u0006\u0010(\u001a\u00020\u001eH\u0016¢\u0006\u0004\b|\u0010&J#\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0\u000e0\u00142\u0006\u0010(\u001a\u00020\u001eH\u0016¢\u0006\u0004\b~\u0010&J7\u0010\u0081\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u000e0\u00142\u000e\u0010c\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u001d2\u0006\u0010\u007f\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J7\u0010\u0084\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0083\u00010\u000e0\u00142\u000e\u0010c\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u001d2\u0006\u0010\u007f\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0082\u0001J;\u0010\u008a\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u00010\u000e0\u00142\u0007\u0010\u0085\u0001\u001a\u00020\u001e2\u0007\u0010\u0086\u0001\u001a\u00020X2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J9\u0010\u008f\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008e\u00010\u000e0\u00142\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010W\u001a\u00020V2\u0006\u0010w\u001a\u00020XH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J1\u0010\u0094\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0093\u00010\u000e0\u00142\b\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0006\u0010w\u001a\u00020XH\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001JH\u0010\u009c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009b\u00010\u000e0\u00142\u0006\u0010R\u001a\u00020\u001e2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00012\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001JM\u0010¡\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030 \u00010\u000e0\u00142\u0006\u0010w\u001a\u00020X2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u001e2\u000e\u0010c\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u001dH\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001JG\u0010¤\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030£\u00010\u000e0\u00142\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020P0\u001dH\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J!\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0006\b¦\u0001\u0010§\u0001J;\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0096@¢\u0006\u0006\b¨\u0001\u0010©\u0001J9\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u000e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0096@¢\u0006\u0006\bª\u0001\u0010©\u0001J1\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020B0\u000e2\u0006\u0010A\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0096@¢\u0006\u0006\b«\u0001\u0010¬\u0001JQ\u0010²\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030±\u00010\u000e0\u00142\u0006\u0010R\u001a\u00020\u001e2\u0016\u0010®\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010\u001d0p2\u0010\u0010°\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¯\u00010pH\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010´\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010µ\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¶\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030·\u00010\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001¨\u0006º\u0001"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/TripsRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "coroutineApolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lma/e;", "fetchQuery", "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/u40;", "contextInput", "()Lmd0/u40;", "Law3/i;", "(Lma/y0;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;)Law3/i;", "", "isPrefetch", "", "", "segments", "Lwg/e0$c;", "trips", "(ZLjava/util/List;)Law3/i;", "filter", "Lwg/j$b;", "filteredTrips", "(Ljava/lang/String;)Law3/i;", "tripViewId", "inviteId", "Lwg/d0$b;", "tripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "tripItemId", "Lwg/c0$b;", "tripItemDetails", "Lwg/o$b;", "manageBooking", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "Lwg/q$b;", "pricingAndRewards", "orderLineNumbers", "Lwg/c$c;", "cancelCar", "orderLineNumber", "Lwg/d$c;", "cancelInsurance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", CancelUrlParams.orderNumber, "Lwg/b$c;", "cancelActivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lwg/r$b;", "itemVoucher", "essentialInfoItemId", "Lwg/n$b;", "itemEssentialInfo", "Lwg/p$b;", "itemManageGuests", "itemId", "Lmd0/m04;", C20314k.a.f69536h, "Lmd0/zl2;", "pageLocation", "Lo30/h$b;", "tripsPlan", "(Ljava/lang/String;Lmd0/m04;Lmd0/zl2;)Law3/i;", "Lmd0/gz3;", "itemInput", "Lmd0/df1;", "newTripInputs", "tripId", "Lo30/c$b;", "saveItemToTrip", "(Lmd0/gz3;Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lmd0/cr3;", "tripEntity", "Lmd0/ir3;", "tripItemInput", "Lo30/i$b;", "unsaveItemFromTrip", "(Lmd0/cr3;Lmd0/ir3;)Law3/i;", "Lwg/i$b;", "editTrip", "Lwg/l$b;", "inviteToTrip", "Lwg/m$b;", "itemEmailItinerary", "inputs", "Lwg/x$b;", "updateEditTrip", "Lwg/z$b;", "sendInviteToTrip", "Lmd0/yq3;", Key.METADATA, "Lo30/b$c;", "tripCreation", "(Lmd0/yq3;)Law3/i;", "Lwg/f$c;", "createTrip", "(Ljava/util/List;)Law3/i;", "Lma/w0;", "location", "Lwg/e$c;", "createInviteTrip", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;)Law3/i;", "Lwg/h$b;", "deleteTrip", "tripItem", "Lwg/s$b;", "moveTripItem", "(Lmd0/ir3;)Law3/i;", "Lwg/u$b;", DeepLinkConstants.TRIPS_PENDING_INVITE, "Lwg/a$c;", "acceptInvite", "viewType", "Lwg/y$b;", "searchBooking", "(Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lwg/k$b;", "findItineraryNumber", "cancellationType", "item", "Lmd0/ht3;", "cancellationAttributes", "Lwg/b0$c;", "cancelTripItem", "(Ljava/lang/String;Lmd0/ir3;Lmd0/ht3;)Law3/i;", "Lmd0/lc0;", "dateRange", "Lwg/f0$b;", "updateItemDates", "(Lmd0/lc0;Lmd0/cr3;Lmd0/ir3;)Law3/i;", "Lmd0/e24;", "alertStatus", "Lwg/g0$b;", "updateItemPriceAlertStatus", "(Lmd0/e24;Lmd0/ir3;)Law3/i;", "Lmd0/mt0;", "lob", "Lmd0/l34;", "variant", "orderId", "Lo30/g$c;", "tripsAttachSavingsBanner", "(Ljava/lang/String;Lmd0/mt0;Lmd0/l34;Ljava/lang/String;)Law3/i;", "toTripId", "toTripName", "Lwg/t$b;", "moveTripItemToTrip", "(Lmd0/ir3;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "Lwg/a0$b;", "sendItineraryEmail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "fetchTrips", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTripItemDetails", "fetchItemEssentialInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/es2;", UrlParamsAndKeys.optionsParam, "Lmd0/i22;", "lodgingInput", "Lwv/a$b;", "reservationBreakfastUpgrade", "(Ljava/lang/String;Lma/w0;Lma/w0;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lna/f;", "headers", "Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsRemoteDataSourceImpl implements TripsRemoteDataSource {

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final GraphQLCoroutinesClient coroutineApolloClient;

    @NotNull
    private final List<HttpHeader> headers;

    public TripsRemoteDataSourceImpl(@NotNull GraphqlClient apolloClient, @NotNull GraphQLCoroutinesClient coroutineApolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(coroutineApolloClient, "coroutineApolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.coroutineApolloClient = coroutineApolloClient;
        this.contextInputProvider = contextInputProvider;
        this.headers = C41062e.m123518e(new HttpHeader(Constants.SERVICE_HEADER_NAME, "trips"));
    }

    private final ContextInput contextInput() {
        return this.contextInputProvider.getContextInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends InterfaceC46510y0.a> Object fetchQuery(InterfaceC46510y0<D> interfaceC46510y0, Continuation<? super C46469e<D>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.coroutineApolloClient, interfaceC46510y0, this.headers, null, continuation, 4, null);
    }

    private final <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(InterfaceC46494q0<D> mutation) {
        return GraphqlClient.DefaultImpls.mutate$default(this.apolloClient, mutation, this.headers, null, 4, null);
    }

    private final <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(InterfaceC46510y0<D> query) {
        return GraphqlClient.DefaultImpls.query$default(this.apolloClient, query, this.headers, null, 4, null);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<AcceptInviteMutation.Data>> acceptInvite(@NotNull String inviteId) {
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        return mutate(new AcceptInviteMutation(contextInput(), new TripInviteInput(inviteId)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CancelActivityMutation.Data>> cancelActivity(@NotNull String tripViewId, @NotNull String tripItemId, List<String> orderLineNumbers, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        return mutate(new CancelActivityMutation(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null), AbstractC46506w0.INSTANCE.m146519c(orderLineNumbers), orderNumber));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CancelCarMutation.Data>> cancelCar(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull List<String> orderLineNumbers) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        return mutate(new CancelCarMutation(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null), orderLineNumbers));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CancelInsuranceMutation.Data>> cancelInsurance(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String orderLineNumber) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        return mutate(new CancelInsuranceMutation(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null), orderLineNumber));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripCancelMutation.Data>> cancelTripItem(@NotNull String cancellationType, @NotNull TripItemInput item, @NotNull TripsCancellationAttributesInput cancellationAttributes) {
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        return mutate(new TripCancelMutation(contextInput(), it3.INSTANCE.m151787b(cancellationType), item, AbstractC46506w0.INSTANCE.m146519c(cancellationAttributes)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CreateTripInviteMutation.Data>> createInviteTrip(@NotNull String tripId, String filter, @NotNull AbstractC46506w0<? extends zl2> location) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(location, "location");
        return mutate(new CreateTripInviteMutation(contextInput(), tripId, location));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CreateTripMutation.Data>> createTrip(@NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new CreateTripMutation(contextInput(), inputs));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<DeleteTripMutation.Data>> deleteTrip(@NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return mutate(new DeleteTripMutation(contextInput(), tripViewId));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<EditTripQuery.Data>> editTrip(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return query(new EditTripQuery(new TripOverviewInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripViewId, 6, null), contextInput()));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    public Object fetchItemEssentialInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super C46469e<ItemEssentialInfoQuery.Data>> continuation) {
        ContextInput contextInput = contextInput();
        return fetchQuery(new ItemEssentialInfoQuery(new EssentialInfoItemInput(str), new TripItemInput(null, null, null, str3, str2, null, 39, null), contextInput), continuation);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    public Object fetchTripItemDetails(@NotNull String str, @NotNull String str2, List<String> list, @NotNull Continuation<? super C46469e<TripDetailsQuery.Data>> continuation) {
        return fetchQuery(new TripDetailsQuery(contextInput(), new TripItemInput(null, AbstractC46506w0.INSTANCE.m146519c(list), null, str2, str, null, 37, null)), continuation);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    public Object fetchTripOverview(@NotNull String str, String str2, List<String> list, @NotNull Continuation<? super C46469e<TripOverviewQuery.Data>> continuation) {
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return fetchQuery(new TripOverviewQuery(contextInput, new TripOverviewInput(null, companion.m146519c(str2), companion.m146519c(list), str, 1, null)), continuation);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    public Object fetchTrips(boolean z14, @NotNull Continuation<? super C46469e<TripsQuery.Data>> continuation) {
        return fetchQuery(new TripsQuery(contextInput(), AbstractC46506w0.INSTANCE.m146518b(Boxing.m123669a(z14)), null, 4, null), continuation);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<FilteredTripsQuery.Data>> filteredTrips(@NotNull String filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return query(new FilteredTripsQuery(contextInput(), new TripsFilterInput(filter)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<FindItineraryNumberQuery.Data>> findItineraryNumber(List<GraphQLPairInput> inputs, @NotNull String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return query(new FindItineraryNumberQuery(contextInput(), AbstractC46506w0.INSTANCE.m146519c(inputs), lv3.INSTANCE.m153504a(viewType)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<InviteToTripQuery.Data>> inviteToTrip(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return query(new InviteToTripQuery(new TripOverviewInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripViewId, 6, null), contextInput()));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemEmailItineraryQuery.Data>> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return query(new ItemEmailItineraryQuery(new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripItemId, tripViewId, null, 38, null), contextInput()));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemEssentialInfoQuery.Data>> itemEssentialInfo(@NotNull String essentialInfoItemId, @NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(essentialInfoItemId, "essentialInfoItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        ContextInput contextInput = contextInput();
        return query(new ItemEssentialInfoQuery(new EssentialInfoItemInput(essentialInfoItemId), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null), contextInput));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemManageGuestQuery.Data>> itemManageGuests(@NotNull String tripViewId, String filter) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return query(new ItemManageGuestQuery(new TripOverviewInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripViewId, 6, null), contextInput()));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemVoucherQuery.Data>> itemVoucher(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return query(new ItemVoucherQuery(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemManageBookingQuery.Data>> manageBooking(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return query(new ItemManageBookingQuery(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<MoveTripItemQuery.Data>> moveTripItem(@NotNull TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        return query(new MoveTripItemQuery(tripItem, contextInput()));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<MoveTripItemToTripMutation.Data>> moveTripItemToTrip(@NotNull TripItemInput tripItem, String toTripId, String toTripName, List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return mutate(new MoveTripItemToTripMutation(contextInput, tripItem, companion.m146519c(toTripId), companion.m146519c(toTripName), companion.m146519c(inputs)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<PendingInviteQuery.Data>> pendingInvite(@NotNull String inviteId) {
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        return query(new PendingInviteQuery(contextInput(), new TripInviteInput(inviteId)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ItemPricingAndRewardsQuery.Data>> pricingAndRewards(@NotNull String tripViewId, @NotNull String tripItemId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return query(new ItemPricingAndRewardsQuery(contextInput(), new TripItemInput(null, null, null, tripItemId, tripViewId, null, 39, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<PrepareChangeCheckoutMutation.Data>> reservationBreakfastUpgrade(@NotNull String tripId, @NotNull AbstractC46506w0<? extends List<PrepareChangeCheckoutOptionInput>> options, @NotNull AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        return mutate(new PrepareChangeCheckoutMutation(contextInput(), tripId, options, lodgingInput));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<SaveItemToTripMutation.Data>> saveItemToTrip(@NotNull TripsPlanInput itemInput, @NotNull List<GraphQLPairInput> newTripInputs, String tripId) {
        Intrinsics.checkNotNullParameter(itemInput, "itemInput");
        Intrinsics.checkNotNullParameter(newTripInputs, "newTripInputs");
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return mutate(new SaveItemToTripMutation(contextInput, companion.m146519c(newTripInputs), itemInput, companion.m146519c(tripId)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<SearchBookingQuery.Data>> searchBooking(List<GraphQLPairInput> inputs, @NotNull String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return query(new SearchBookingQuery(contextInput(), AbstractC46506w0.INSTANCE.m146519c(inputs), a14.INSTANCE.m147027a(viewType)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<SendInviteToTripMutation.Data>> sendInviteToTrip(@NotNull String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new SendInviteToTripMutation(contextInput(), new TripOverviewInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripViewId, 6, null), inputs));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<SendItineraryEmailMutation.Data>> sendItineraryEmail(@NotNull String tripViewId, @NotNull String tripItemId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new SendItineraryEmailMutation(contextInput(), new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripItemId, tripViewId, null, 38, null), inputs));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<CreationQuery.Data>> tripCreation(TripCreationMetadataInput metadata) {
        return GraphqlClient.DefaultImpls.query$default(this.apolloClient, new CreationQuery(AbstractC46506w0.INSTANCE.m146519c(metadata), contextInput()), null, null, 6, null);
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripDetailsQuery.Data>> tripItemDetails(@NotNull String tripViewId, @NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        return query(new TripDetailsQuery(contextInput(), new TripItemInput(null, AbstractC46506w0.INSTANCE.m146519c(segments), null, tripItemId, tripViewId, null, 37, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripOverviewQuery.Data>> tripOverview(@NotNull String tripViewId, String inviteId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return query(new TripOverviewQuery(contextInput, new TripOverviewInput(null, companion.m146519c(inviteId), companion.m146519c(segments), tripViewId, 1, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripsQuery.Data>> trips(boolean isPrefetch, List<String> segments) {
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return query(new TripsQuery(contextInput, companion.m146518b(Boolean.valueOf(isPrefetch)), companion.m146519c(segments)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripsAttachSavingsQuery.Data>> tripsAttachSavingsBanner(@NotNull String tripId, mt0 lob, l34 variant, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return query(new TripsAttachSavingsQuery(contextInput, tripId, companion.m146518b(orderId), companion.m146519c(lob), companion.m146519c(variant)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<TripsPlanQuery.Data>> tripsPlan(@NotNull String itemId, TripsSaveItemAttributesInput attributes, zl2 pageLocation) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        ContextInput contextInput = contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return query(new TripsPlanQuery(contextInput, new TripsPlanInput(companion.m146519c(attributes), itemId, companion.m146519c(pageLocation), null, null, null, null, Constants.SWIPE_MIN_DISTANCE, null)));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<UnsaveItemFromTripMutation.Data>> unsaveItemFromTrip(@NotNull cr3 tripEntity, @NotNull TripItemInput tripItemInput) {
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(tripItemInput, "tripItemInput");
        return mutate(new UnsaveItemFromTripMutation(contextInput(), tripEntity, tripItemInput));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<SaveEditTripMutation.Data>> updateEditTrip(@NotNull String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new SaveEditTripMutation(contextInput(), new TripOverviewInput(AbstractC46506w0.INSTANCE.m146519c(filter), null, null, tripViewId, 6, null), inputs));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<UpdateItemDatesMutation.Data>> updateItemDates(@NotNull DateRangeInput dateRange, @NotNull cr3 tripEntity, @NotNull TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        return mutate(new UpdateItemDatesMutation(contextInput(), dateRange, tripEntity, tripItem));
    }

    @Override // com.expedia.bookings.services.trips.TripsRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<UpdateItemPriceAlertStatusMutation.Data>> updateItemPriceAlertStatus(@NotNull e24 alertStatus, @NotNull TripItemInput tripItem) {
        Intrinsics.checkNotNullParameter(alertStatus, "alertStatus");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        return mutate(new UpdateItemPriceAlertStatusMutation(contextInput(), alertStatus, tripItem));
    }
}
