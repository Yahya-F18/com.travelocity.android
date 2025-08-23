package com.expedia.bookings.services.trips;

import aw3.InterfaceC5604i;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.AbstractC46506w0;
import ma.C46469e;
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
import md0.l34;
import md0.mt0;
import md0.zl2;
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
@Metadata(m122959d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u00072\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\u0017\u0010\u0014J+\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u001aJ9\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u001f\u0010\u0014J3\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H&¢\u0006\u0004\b\"\u0010#JC\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u0005H&¢\u0006\u0004\b&\u0010'J+\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&¢\u0006\u0004\b)\u0010\u001aJ3\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\b0\u00072\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&¢\u0006\u0004\b,\u0010#J-\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b.\u0010\u001aJ7\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\b0\u00072\u0006\u0010/\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H&¢\u0006\u0004\b5\u00106J;\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\b0\u00072\u0006\u00108\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b=\u0010>J+\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\b0\u00072\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH&¢\u0006\u0004\bD\u0010EJ5\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\bG\u0010#J-\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\bI\u0010\u001aJ-\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\bK\u0010\u001aJC\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010L\u001a\b\u0012\u0004\u0012\u0002090\u0004H&¢\u0006\u0004\bN\u0010OJ;\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010L\u001a\b\u0012\u0004\u0012\u0002090\u0004H&¢\u0006\u0004\bQ\u0010\u0014J;\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010L\u001a\b\u0012\u0004\u0012\u0002090\u0004H&¢\u0006\u0004\bS\u0010\u0014J%\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\b0\u00072\b\u0010U\u001a\u0004\u0018\u00010TH&¢\u0006\u0004\bW\u0010XJ)\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0\b0\u00072\f\u0010L\u001a\b\u0012\u0004\u0012\u0002090\u0004H&¢\u0006\u0004\bZ\u0010[J=\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0\b0\u00072\u0006\u0010;\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\\H&¢\u0006\u0004\b_\u0010`J#\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\b0\u00072\u0006\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\bb\u0010\u000fJ#\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\b0\u00072\u0006\u0010c\u001a\u00020AH&¢\u0006\u0004\be\u0010fJG\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0\b0\u00072\u0006\u0010c\u001a\u00020A2\b\u0010g\u001a\u0004\u0018\u00010\u00052\b\u0010h\u001a\u0004\u0018\u00010\u00052\u000e\u0010L\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0004H&¢\u0006\u0004\bj\u0010kJ#\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0\b0\u00072\u0006\u0010\u0011\u001a\u00020\u0005H&¢\u0006\u0004\bm\u0010\u000fJ#\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0\b0\u00072\u0006\u0010\u0011\u001a\u00020\u0005H&¢\u0006\u0004\bo\u0010\u000fJ3\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0\b0\u00072\u000e\u0010L\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00042\u0006\u0010p\u001a\u00020\u0005H&¢\u0006\u0004\br\u0010sJ3\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\b0\u00072\u000e\u0010L\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00042\u0006\u0010p\u001a\u00020\u0005H&¢\u0006\u0004\bu\u0010sJ3\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0\b0\u00072\u0006\u0010v\u001a\u00020\u00052\u0006\u0010w\u001a\u00020A2\u0006\u0010y\u001a\u00020xH&¢\u0006\u0004\b{\u0010|J6\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0\b0\u00072\u0006\u0010~\u001a\u00020}2\u0006\u0010@\u001a\u00020?2\u0006\u0010c\u001a\u00020AH&¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J1\u0010\u0085\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010\b0\u00072\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010c\u001a\u00020AH&¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JH\u0010\u008d\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010\b0\u00072\u0006\u0010;\u001a\u00020\u00052\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u0005H&¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JQ\u0010\u0094\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0093\u00010\b0\u00072\u0006\u0010;\u001a\u00020\u00052\u0016\u0010\u0090\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u008f\u0001\u0018\u00010\u00040\\2\u0010\u0010\u0092\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u00010\\H&¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J!\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J;\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H¦@¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J9\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H¦@¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J1\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020+0\b2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H¦@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009d\u0001"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/TripsRemoteDataSource;", "", "", "isPrefetch", "", "", "segments", "Law3/i;", "Lma/e;", "Lwg/e0$c;", "trips", "(ZLjava/util/List;)Law3/i;", "filter", "Lwg/j$b;", "filteredTrips", "(Ljava/lang/String;)Law3/i;", "tripViewId", "inviteId", "Lwg/d0$b;", "tripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "tripItemId", "Lwg/c0$b;", "tripItemDetails", "Lwg/o$b;", "manageBooking", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "Lwg/q$b;", "pricingAndRewards", "orderLineNumbers", "Lwg/c$c;", "cancelCar", "orderLineNumber", "Lwg/d$c;", "cancelInsurance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", CancelUrlParams.orderNumber, "Lwg/b$c;", "cancelActivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lwg/r$b;", "itemVoucher", "essentialInfoItemId", "Lwg/n$b;", "itemEssentialInfo", "Lwg/p$b;", "itemManageGuests", "itemId", "Lmd0/m04;", C20314k.a.f69536h, "Lmd0/zl2;", "pageLocation", "Lo30/h$b;", "tripsPlan", "(Ljava/lang/String;Lmd0/m04;Lmd0/zl2;)Law3/i;", "Lmd0/gz3;", "itemInput", "Lmd0/df1;", "newTripInputs", "tripId", "Lo30/c$b;", "saveItemToTrip", "(Lmd0/gz3;Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lmd0/cr3;", "tripEntity", "Lmd0/ir3;", "tripItemInput", "Lo30/i$b;", "unsaveItemFromTrip", "(Lmd0/cr3;Lmd0/ir3;)Law3/i;", "Lwg/m$b;", "itemEmailItinerary", "Lwg/i$b;", "editTrip", "Lwg/l$b;", "inviteToTrip", "inputs", "Lwg/a0$b;", "sendItineraryEmail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "Lwg/x$b;", "updateEditTrip", "Lwg/z$b;", "sendInviteToTrip", "Lmd0/yq3;", Key.METADATA, "Lo30/b$c;", "tripCreation", "(Lmd0/yq3;)Law3/i;", "Lwg/f$c;", "createTrip", "(Ljava/util/List;)Law3/i;", "Lma/w0;", "location", "Lwg/e$c;", "createInviteTrip", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;)Law3/i;", "Lwg/h$b;", "deleteTrip", "tripItem", "Lwg/s$b;", "moveTripItem", "(Lmd0/ir3;)Law3/i;", "toTripId", "toTripName", "Lwg/t$b;", "moveTripItemToTrip", "(Lmd0/ir3;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "Lwg/u$b;", DeepLinkConstants.TRIPS_PENDING_INVITE, "Lwg/a$c;", "acceptInvite", "viewType", "Lwg/y$b;", "searchBooking", "(Ljava/util/List;Ljava/lang/String;)Law3/i;", "Lwg/k$b;", "findItineraryNumber", "cancellationType", "item", "Lmd0/ht3;", "cancellationAttributes", "Lwg/b0$c;", "cancelTripItem", "(Ljava/lang/String;Lmd0/ir3;Lmd0/ht3;)Law3/i;", "Lmd0/lc0;", "dateRange", "Lwg/f0$b;", "updateItemDates", "(Lmd0/lc0;Lmd0/cr3;Lmd0/ir3;)Law3/i;", "Lmd0/e24;", "alertStatus", "Lwg/g0$b;", "updateItemPriceAlertStatus", "(Lmd0/e24;Lmd0/ir3;)Law3/i;", "Lmd0/mt0;", "lob", "Lmd0/l34;", "variant", "orderId", "Lo30/g$c;", "tripsAttachSavingsBanner", "(Ljava/lang/String;Lmd0/mt0;Lmd0/l34;Ljava/lang/String;)Law3/i;", "Lmd0/es2;", UrlParamsAndKeys.optionsParam, "Lmd0/i22;", "lodgingInput", "Lwv/a$b;", "reservationBreakfastUpgrade", "(Ljava/lang/String;Lma/w0;Lma/w0;)Law3/i;", "fetchTrips", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTripItemDetails", "fetchItemEssentialInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripsRemoteDataSource {
    @NotNull
    InterfaceC5604i<C46469e<AcceptInviteMutation.Data>> acceptInvite(@NotNull String inviteId);

    @NotNull
    InterfaceC5604i<C46469e<CancelActivityMutation.Data>> cancelActivity(@NotNull String tripViewId, @NotNull String tripItemId, List<String> orderLineNumbers, @NotNull String orderNumber);

    @NotNull
    InterfaceC5604i<C46469e<CancelCarMutation.Data>> cancelCar(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull List<String> orderLineNumbers);

    @NotNull
    InterfaceC5604i<C46469e<CancelInsuranceMutation.Data>> cancelInsurance(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String orderLineNumber);

    @NotNull
    InterfaceC5604i<C46469e<TripCancelMutation.Data>> cancelTripItem(@NotNull String cancellationType, @NotNull TripItemInput item, @NotNull TripsCancellationAttributesInput cancellationAttributes);

    @NotNull
    InterfaceC5604i<C46469e<CreateTripInviteMutation.Data>> createInviteTrip(@NotNull String tripId, String filter, @NotNull AbstractC46506w0<? extends zl2> location);

    @NotNull
    InterfaceC5604i<C46469e<CreateTripMutation.Data>> createTrip(@NotNull List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<DeleteTripMutation.Data>> deleteTrip(@NotNull String tripViewId);

    @NotNull
    InterfaceC5604i<C46469e<EditTripQuery.Data>> editTrip(@NotNull String tripViewId, String filter);

    Object fetchItemEssentialInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super C46469e<ItemEssentialInfoQuery.Data>> continuation);

    Object fetchTripItemDetails(@NotNull String str, @NotNull String str2, List<String> list, @NotNull Continuation<? super C46469e<TripDetailsQuery.Data>> continuation);

    Object fetchTripOverview(@NotNull String str, String str2, List<String> list, @NotNull Continuation<? super C46469e<TripOverviewQuery.Data>> continuation);

    Object fetchTrips(boolean z14, @NotNull Continuation<? super C46469e<TripsQuery.Data>> continuation);

    @NotNull
    InterfaceC5604i<C46469e<FilteredTripsQuery.Data>> filteredTrips(@NotNull String filter);

    @NotNull
    InterfaceC5604i<C46469e<FindItineraryNumberQuery.Data>> findItineraryNumber(List<GraphQLPairInput> inputs, @NotNull String viewType);

    @NotNull
    InterfaceC5604i<C46469e<InviteToTripQuery.Data>> inviteToTrip(@NotNull String tripViewId, String filter);

    @NotNull
    InterfaceC5604i<C46469e<ItemEmailItineraryQuery.Data>> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, String filter);

    @NotNull
    InterfaceC5604i<C46469e<ItemEssentialInfoQuery.Data>> itemEssentialInfo(@NotNull String essentialInfoItemId, @NotNull String tripViewId, @NotNull String tripItemId);

    @NotNull
    InterfaceC5604i<C46469e<ItemManageGuestQuery.Data>> itemManageGuests(@NotNull String tripViewId, String filter);

    @NotNull
    InterfaceC5604i<C46469e<ItemVoucherQuery.Data>> itemVoucher(@NotNull String tripViewId, @NotNull String tripItemId);

    @NotNull
    InterfaceC5604i<C46469e<ItemManageBookingQuery.Data>> manageBooking(@NotNull String tripViewId, @NotNull String tripItemId);

    @NotNull
    InterfaceC5604i<C46469e<MoveTripItemQuery.Data>> moveTripItem(@NotNull TripItemInput tripItem);

    @NotNull
    InterfaceC5604i<C46469e<MoveTripItemToTripMutation.Data>> moveTripItemToTrip(@NotNull TripItemInput tripItem, String toTripId, String toTripName, List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<PendingInviteQuery.Data>> pendingInvite(@NotNull String inviteId);

    @NotNull
    InterfaceC5604i<C46469e<ItemPricingAndRewardsQuery.Data>> pricingAndRewards(@NotNull String tripViewId, @NotNull String tripItemId);

    @NotNull
    InterfaceC5604i<C46469e<PrepareChangeCheckoutMutation.Data>> reservationBreakfastUpgrade(@NotNull String tripId, @NotNull AbstractC46506w0<? extends List<PrepareChangeCheckoutOptionInput>> options, @NotNull AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput);

    @NotNull
    InterfaceC5604i<C46469e<SaveItemToTripMutation.Data>> saveItemToTrip(@NotNull TripsPlanInput itemInput, @NotNull List<GraphQLPairInput> newTripInputs, String tripId);

    @NotNull
    InterfaceC5604i<C46469e<SearchBookingQuery.Data>> searchBooking(List<GraphQLPairInput> inputs, @NotNull String viewType);

    @NotNull
    InterfaceC5604i<C46469e<SendInviteToTripMutation.Data>> sendInviteToTrip(@NotNull String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<SendItineraryEmailMutation.Data>> sendItineraryEmail(@NotNull String tripViewId, @NotNull String tripItemId, String filter, @NotNull List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<CreationQuery.Data>> tripCreation(TripCreationMetadataInput metadata);

    @NotNull
    InterfaceC5604i<C46469e<TripDetailsQuery.Data>> tripItemDetails(@NotNull String tripViewId, @NotNull String tripItemId, List<String> segments);

    @NotNull
    InterfaceC5604i<C46469e<TripOverviewQuery.Data>> tripOverview(@NotNull String tripViewId, String inviteId, List<String> segments);

    @NotNull
    InterfaceC5604i<C46469e<TripsQuery.Data>> trips(boolean isPrefetch, List<String> segments);

    @NotNull
    InterfaceC5604i<C46469e<TripsAttachSavingsQuery.Data>> tripsAttachSavingsBanner(@NotNull String tripId, mt0 lob, l34 variant, @NotNull String orderId);

    @NotNull
    InterfaceC5604i<C46469e<TripsPlanQuery.Data>> tripsPlan(@NotNull String itemId, TripsSaveItemAttributesInput attributes, zl2 pageLocation);

    @NotNull
    InterfaceC5604i<C46469e<UnsaveItemFromTripMutation.Data>> unsaveItemFromTrip(@NotNull cr3 tripEntity, @NotNull TripItemInput tripItemInput);

    @NotNull
    InterfaceC5604i<C46469e<SaveEditTripMutation.Data>> updateEditTrip(@NotNull String tripViewId, String filter, @NotNull List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<UpdateItemDatesMutation.Data>> updateItemDates(@NotNull DateRangeInput dateRange, @NotNull cr3 tripEntity, @NotNull TripItemInput tripItem);

    @NotNull
    InterfaceC5604i<C46469e<UpdateItemPriceAlertStatusMutation.Data>> updateItemPriceAlertStatus(@NotNull e24 alertStatus, @NotNull TripItemInput tripItem);
}
