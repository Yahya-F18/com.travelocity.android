package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.utils.Constants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelOffer.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0010 \u001a\u00020\u0010\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010$\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010'\u001a\u00020\u0010\u0012\b\u0010(\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010)\u001a\u00020\b\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010-\u001a\u00020\u0019\u0012\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d\u0012\u000e\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001d\u0012\b\u00101\u001a\u0004\u0018\u000102\u0012\u0006\u00103\u001a\u00020\u0019\u0012\u0006\u00104\u001a\u00020\u0019\u0012\u0006\u00105\u001a\u00020\u0019\u0012\b\u00106\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\b\u0010l\u001a\u0004\u0018\u00010mJ\u0006\u0010\u0013\u001a\u00020\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\bHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010t\u001a\u00020\fHÆ\u0003J\t\u0010u\u001a\u00020\u000eHÆ\u0003J\t\u0010v\u001a\u00020\u0010HÆ\u0003J\t\u0010w\u001a\u00020\u000eHÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0019HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\u0012\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0003J\u0010\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0010HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0010HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\bHÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0019HÆ\u0003J\u0012\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001dHÆ\u0003J\u0012\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u000102HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0019HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u000107HÆ\u0003JÐ\u0003\u0010\u0096\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010 \u001a\u00020\u00102\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010'\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010)\u001a\u00020\b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010-\u001a\u00020\u00192\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001d2\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u00020\u00192\b\b\u0002\u00104\u001a\u00020\u00192\b\b\u0002\u00105\u001a\u00020\u00192\n\b\u0002\u00106\u001a\u0004\u0018\u000107HÆ\u0001J\u0015\u0010\u0097\u0001\u001a\u00020\u00192\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0010HÖ\u0001J\n\u0010\u009a\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010FR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010;R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010;R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010;R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010;R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010;R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010\u001a\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010PR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010;R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\bT\u0010SR\u0011\u0010 \u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bU\u0010HR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0013\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bX\u0010WR\u0013\u0010$\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bY\u0010WR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010;R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010;R\u0011\u0010'\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010HR\u0013\u0010(\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b]\u0010WR\u0011\u0010)\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b^\u0010@R\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010;R\u0011\u0010-\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bb\u0010PR\u0019\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bc\u0010SR\u0019\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bd\u0010SR\u0013\u00101\u001a\u0004\u0018\u000102¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0011\u00103\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bg\u0010PR\u0011\u00104\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bh\u0010PR\u0011\u00105\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bi\u0010PR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\bj\u0010k¨\u0006\u009b\u0001"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/HotelOffer;", "", "id", "", "name", "englishName", "shortDescription", "regionId", "", PlaceTypes.ADDRESS, "Lcom/expedia/bookings/data/multiitem/Address;", "starRating", "", "averageReview", "", "reviewCount", "", "recommendationPercentage", "thumbnailUrl", "thumbnailUrlRoot", "roomRatePlanDescription", "roomLongDescription", "ratePlanCode", "roomTypeCode", "vip", "", "isGTTEligible", PlaceTypes.NEIGHBORHOOD, "roomAmenities", "", "Lcom/expedia/bookings/data/multiitem/Amenity;", "bedTypes", "roomsLeft", "referenceBasePrice", "Lcom/expedia/bookings/data/multiitem/Price;", "referenceTaxesAndFees", "referenceTotalPrice", "checkInDate", "checkOutDate", "nights", "avgReferencePricePerNight", "rateRuleId", "promotion", "Lcom/expedia/bookings/data/multiitem/Promotion;", "inventoryType", "threePI", "featuredAmenities", "amenityMessages", "Lcom/expedia/bookings/data/multiitem/AmenityMessage;", "mandatoryFees", "Lcom/expedia/bookings/data/multiitem/MandatoryFees;", "memberDeal", "sourceTypeRestricted", "sameDayDRR", "cancellationPolicy", "Lcom/expedia/bookings/data/multiitem/CancellationPolicy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/expedia/bookings/data/multiitem/Address;DFIFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/util/List;Ljava/util/List;ILcom/expedia/bookings/data/multiitem/Price;Lcom/expedia/bookings/data/multiitem/Price;Lcom/expedia/bookings/data/multiitem/Price;Ljava/lang/String;Ljava/lang/String;ILcom/expedia/bookings/data/multiitem/Price;JLcom/expedia/bookings/data/multiitem/Promotion;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/multiitem/MandatoryFees;ZZZLcom/expedia/bookings/data/multiitem/CancellationPolicy;)V", "getId", "()Ljava/lang/String;", "getName", "getEnglishName", "getShortDescription", "getRegionId", "()J", "getAddress", "()Lcom/expedia/bookings/data/multiitem/Address;", "getStarRating", "()D", "getAverageReview", "()F", "getReviewCount", "()I", "getRecommendationPercentage", "getThumbnailUrl", "getRoomRatePlanDescription", "getRoomLongDescription", "getRatePlanCode", "getRoomTypeCode", "getVip", "()Z", "getNeighborhood", "getRoomAmenities", "()Ljava/util/List;", "getBedTypes", "getRoomsLeft", "getReferenceBasePrice", "()Lcom/expedia/bookings/data/multiitem/Price;", "getReferenceTaxesAndFees", "getReferenceTotalPrice", "getCheckInDate", "getCheckOutDate", "getNights", "getAvgReferencePricePerNight", "getRateRuleId", "getPromotion", "()Lcom/expedia/bookings/data/multiitem/Promotion;", "getInventoryType", "getThreePI", "getFeaturedAmenities", "getAmenityMessages", "getMandatoryFees", "()Lcom/expedia/bookings/data/multiitem/MandatoryFees;", "getMemberDeal", "getSourceTypeRestricted", "getSameDayDRR", "getCancellationPolicy", "()Lcom/expedia/bookings/data/multiitem/CancellationPolicy;", "hotelOfferReferenceTotalPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "copy", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelOffer {
    private final Address address;
    private final List<AmenityMessage> amenityMessages;
    private final float averageReview;
    private final Price avgReferencePricePerNight;

    @NotNull
    private final List<Amenity> bedTypes;
    private final CancellationPolicy cancellationPolicy;
    private final String checkInDate;
    private final String checkOutDate;

    @NotNull
    private final String englishName;
    private final List<String> featuredAmenities;

    @NotNull
    private final String id;
    private final String inventoryType;
    private final boolean isGTTEligible;
    private final MandatoryFees mandatoryFees;
    private final boolean memberDeal;

    @NotNull
    private final String name;

    @NotNull
    private final String neighborhood;
    private final int nights;
    private final Promotion promotion;

    @NotNull
    private final String ratePlanCode;
    private final long rateRuleId;
    private final float recommendationPercentage;
    private final Price referenceBasePrice;
    private final Price referenceTaxesAndFees;
    private final Price referenceTotalPrice;
    private final long regionId;
    private final int reviewCount;
    private final List<Amenity> roomAmenities;

    @NotNull
    private final String roomLongDescription;

    @NotNull
    private final String roomRatePlanDescription;

    @NotNull
    private final String roomTypeCode;
    private final int roomsLeft;
    private final boolean sameDayDRR;

    @NotNull
    private final String shortDescription;
    private final boolean sourceTypeRestricted;
    private final double starRating;
    private final boolean threePI;

    @NotNull
    private final String thumbnailUrl;
    private final String thumbnailUrlRoot;
    private final boolean vip;

    public HotelOffer(@NotNull String id4, @NotNull String name, @NotNull String englishName, @NotNull String shortDescription, long j14, Address address, double d14, float f14, int i14, float f15, @NotNull String thumbnailUrl, String str, @NotNull String roomRatePlanDescription, @NotNull String roomLongDescription, @NotNull String ratePlanCode, @NotNull String roomTypeCode, boolean z14, boolean z15, @NotNull String neighborhood, List<Amenity> list, @NotNull List<Amenity> bedTypes, int i15, Price price, Price price2, Price price3, String str2, String str3, int i16, Price price4, long j15, Promotion promotion, String str4, boolean z16, List<String> list2, List<AmenityMessage> list3, MandatoryFees mandatoryFees, boolean z17, boolean z18, boolean z19, CancellationPolicy cancellationPolicy) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(roomRatePlanDescription, "roomRatePlanDescription");
        Intrinsics.checkNotNullParameter(roomLongDescription, "roomLongDescription");
        Intrinsics.checkNotNullParameter(ratePlanCode, "ratePlanCode");
        Intrinsics.checkNotNullParameter(roomTypeCode, "roomTypeCode");
        Intrinsics.checkNotNullParameter(neighborhood, "neighborhood");
        Intrinsics.checkNotNullParameter(bedTypes, "bedTypes");
        this.id = id4;
        this.name = name;
        this.englishName = englishName;
        this.shortDescription = shortDescription;
        this.regionId = j14;
        this.address = address;
        this.starRating = d14;
        this.averageReview = f14;
        this.reviewCount = i14;
        this.recommendationPercentage = f15;
        this.thumbnailUrl = thumbnailUrl;
        this.thumbnailUrlRoot = str;
        this.roomRatePlanDescription = roomRatePlanDescription;
        this.roomLongDescription = roomLongDescription;
        this.ratePlanCode = ratePlanCode;
        this.roomTypeCode = roomTypeCode;
        this.vip = z14;
        this.isGTTEligible = z15;
        this.neighborhood = neighborhood;
        this.roomAmenities = list;
        this.bedTypes = bedTypes;
        this.roomsLeft = i15;
        this.referenceBasePrice = price;
        this.referenceTaxesAndFees = price2;
        this.referenceTotalPrice = price3;
        this.checkInDate = str2;
        this.checkOutDate = str3;
        this.nights = i16;
        this.avgReferencePricePerNight = price4;
        this.rateRuleId = j15;
        this.promotion = promotion;
        this.inventoryType = str4;
        this.threePI = z16;
        this.featuredAmenities = list2;
        this.amenityMessages = list3;
        this.mandatoryFees = mandatoryFees;
        this.memberDeal = z17;
        this.sourceTypeRestricted = z18;
        this.sameDayDRR = z19;
        this.cancellationPolicy = cancellationPolicy;
    }

    /* renamed from: component12, reason: from getter */
    private final String getThumbnailUrlRoot() {
        return this.thumbnailUrlRoot;
    }

    public static /* synthetic */ HotelOffer copy$default(HotelOffer hotelOffer, String str, String str2, String str3, String str4, long j14, Address address, double d14, float f14, int i14, float f15, String str5, String str6, String str7, String str8, String str9, String str10, boolean z14, boolean z15, String str11, List list, List list2, int i15, Price price, Price price2, Price price3, String str12, String str13, int i16, Price price4, long j15, Promotion promotion, String str14, boolean z16, List list3, List list4, MandatoryFees mandatoryFees, boolean z17, boolean z18, boolean z19, CancellationPolicy cancellationPolicy, int i17, int i18, Object obj) {
        String str15;
        String str16;
        long j16;
        String str17 = (i17 & 1) != 0 ? hotelOffer.id : str;
        String str18 = (i17 & 2) != 0 ? hotelOffer.name : str2;
        String str19 = (i17 & 4) != 0 ? hotelOffer.englishName : str3;
        String str20 = (i17 & 8) != 0 ? hotelOffer.shortDescription : str4;
        long j17 = (i17 & 16) != 0 ? hotelOffer.regionId : j14;
        Address address2 = (i17 & 32) != 0 ? hotelOffer.address : address;
        double d15 = (i17 & 64) != 0 ? hotelOffer.starRating : d14;
        float f16 = (i17 & 128) != 0 ? hotelOffer.averageReview : f14;
        int i19 = (i17 & 256) != 0 ? hotelOffer.reviewCount : i14;
        float f17 = (i17 & 512) != 0 ? hotelOffer.recommendationPercentage : f15;
        String str21 = (i17 & 1024) != 0 ? hotelOffer.thumbnailUrl : str5;
        String str22 = str17;
        String str23 = (i17 & 2048) != 0 ? hotelOffer.thumbnailUrlRoot : str6;
        String str24 = (i17 & 4096) != 0 ? hotelOffer.roomRatePlanDescription : str7;
        String str25 = (i17 & Segment.SIZE) != 0 ? hotelOffer.roomLongDescription : str8;
        String str26 = (i17 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? hotelOffer.ratePlanCode : str9;
        String str27 = (i17 & 32768) != 0 ? hotelOffer.roomTypeCode : str10;
        boolean z24 = (i17 & 65536) != 0 ? hotelOffer.vip : z14;
        boolean z25 = (i17 & 131072) != 0 ? hotelOffer.isGTTEligible : z15;
        String str28 = (i17 & 262144) != 0 ? hotelOffer.neighborhood : str11;
        List list5 = (i17 & 524288) != 0 ? hotelOffer.roomAmenities : list;
        List list6 = (i17 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? hotelOffer.bedTypes : list2;
        int i24 = (i17 & 2097152) != 0 ? hotelOffer.roomsLeft : i15;
        Price price5 = (i17 & 4194304) != 0 ? hotelOffer.referenceBasePrice : price;
        Price price6 = (i17 & 8388608) != 0 ? hotelOffer.referenceTaxesAndFees : price2;
        Price price7 = (i17 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? hotelOffer.referenceTotalPrice : price3;
        String str29 = (i17 & 33554432) != 0 ? hotelOffer.checkInDate : str12;
        String str30 = (i17 & 67108864) != 0 ? hotelOffer.checkOutDate : str13;
        int i25 = (i17 & 134217728) != 0 ? hotelOffer.nights : i16;
        Price price8 = (i17 & 268435456) != 0 ? hotelOffer.avgReferencePricePerNight : price4;
        if ((i17 & 536870912) != 0) {
            str15 = str26;
            str16 = str18;
            j16 = hotelOffer.rateRuleId;
        } else {
            str15 = str26;
            str16 = str18;
            j16 = j15;
        }
        return hotelOffer.copy(str22, str16, str19, str20, j17, address2, d15, f16, i19, f17, str21, str23, str24, str25, str15, str27, z24, z25, str28, list5, list6, i24, price5, price6, price7, str29, str30, i25, price8, j16, (i17 & 1073741824) != 0 ? hotelOffer.promotion : promotion, (i17 & Integer.MIN_VALUE) != 0 ? hotelOffer.inventoryType : str14, (i18 & 1) != 0 ? hotelOffer.threePI : z16, (i18 & 2) != 0 ? hotelOffer.featuredAmenities : list3, (i18 & 4) != 0 ? hotelOffer.amenityMessages : list4, (i18 & 8) != 0 ? hotelOffer.mandatoryFees : mandatoryFees, (i18 & 16) != 0 ? hotelOffer.memberDeal : z17, (i18 & 32) != 0 ? hotelOffer.sourceTypeRestricted : z18, (i18 & 64) != 0 ? hotelOffer.sameDayDRR : z19, (i18 & 128) != 0 ? hotelOffer.cancellationPolicy : cancellationPolicy);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final float getRecommendationPercentage() {
        return this.recommendationPercentage;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getRoomRatePlanDescription() {
        return this.roomRatePlanDescription;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getRoomLongDescription() {
        return this.roomLongDescription;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getVip() {
        return this.vip;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getIsGTTEligible() {
        return this.isGTTEligible;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final String getNeighborhood() {
        return this.neighborhood;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<Amenity> component20() {
        return this.roomAmenities;
    }

    @NotNull
    public final List<Amenity> component21() {
        return this.bedTypes;
    }

    /* renamed from: component22, reason: from getter */
    public final int getRoomsLeft() {
        return this.roomsLeft;
    }

    /* renamed from: component23, reason: from getter */
    public final Price getReferenceBasePrice() {
        return this.referenceBasePrice;
    }

    /* renamed from: component24, reason: from getter */
    public final Price getReferenceTaxesAndFees() {
        return this.referenceTaxesAndFees;
    }

    /* renamed from: component25, reason: from getter */
    public final Price getReferenceTotalPrice() {
        return this.referenceTotalPrice;
    }

    /* renamed from: component26, reason: from getter */
    public final String getCheckInDate() {
        return this.checkInDate;
    }

    /* renamed from: component27, reason: from getter */
    public final String getCheckOutDate() {
        return this.checkOutDate;
    }

    /* renamed from: component28, reason: from getter */
    public final int getNights() {
        return this.nights;
    }

    /* renamed from: component29, reason: from getter */
    public final Price getAvgReferencePricePerNight() {
        return this.avgReferencePricePerNight;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEnglishName() {
        return this.englishName;
    }

    /* renamed from: component30, reason: from getter */
    public final long getRateRuleId() {
        return this.rateRuleId;
    }

    /* renamed from: component31, reason: from getter */
    public final Promotion getPromotion() {
        return this.promotion;
    }

    /* renamed from: component32, reason: from getter */
    public final String getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: component33, reason: from getter */
    public final boolean getThreePI() {
        return this.threePI;
    }

    public final List<String> component34() {
        return this.featuredAmenities;
    }

    public final List<AmenityMessage> component35() {
        return this.amenityMessages;
    }

    /* renamed from: component36, reason: from getter */
    public final MandatoryFees getMandatoryFees() {
        return this.mandatoryFees;
    }

    /* renamed from: component37, reason: from getter */
    public final boolean getMemberDeal() {
        return this.memberDeal;
    }

    /* renamed from: component38, reason: from getter */
    public final boolean getSourceTypeRestricted() {
        return this.sourceTypeRestricted;
    }

    /* renamed from: component39, reason: from getter */
    public final boolean getSameDayDRR() {
        return this.sameDayDRR;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    /* renamed from: component40, reason: from getter */
    public final CancellationPolicy getCancellationPolicy() {
        return this.cancellationPolicy;
    }

    /* renamed from: component5, reason: from getter */
    public final long getRegionId() {
        return this.regionId;
    }

    /* renamed from: component6, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* renamed from: component7, reason: from getter */
    public final double getStarRating() {
        return this.starRating;
    }

    /* renamed from: component8, reason: from getter */
    public final float getAverageReview() {
        return this.averageReview;
    }

    /* renamed from: component9, reason: from getter */
    public final int getReviewCount() {
        return this.reviewCount;
    }

    @NotNull
    public final HotelOffer copy(@NotNull String id4, @NotNull String name, @NotNull String englishName, @NotNull String shortDescription, long regionId, Address address, double starRating, float averageReview, int reviewCount, float recommendationPercentage, @NotNull String thumbnailUrl, String thumbnailUrlRoot, @NotNull String roomRatePlanDescription, @NotNull String roomLongDescription, @NotNull String ratePlanCode, @NotNull String roomTypeCode, boolean vip, boolean isGTTEligible, @NotNull String neighborhood, List<Amenity> roomAmenities, @NotNull List<Amenity> bedTypes, int roomsLeft, Price referenceBasePrice, Price referenceTaxesAndFees, Price referenceTotalPrice, String checkInDate, String checkOutDate, int nights, Price avgReferencePricePerNight, long rateRuleId, Promotion promotion, String inventoryType, boolean threePI, List<String> featuredAmenities, List<AmenityMessage> amenityMessages, MandatoryFees mandatoryFees, boolean memberDeal, boolean sourceTypeRestricted, boolean sameDayDRR, CancellationPolicy cancellationPolicy) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(roomRatePlanDescription, "roomRatePlanDescription");
        Intrinsics.checkNotNullParameter(roomLongDescription, "roomLongDescription");
        Intrinsics.checkNotNullParameter(ratePlanCode, "ratePlanCode");
        Intrinsics.checkNotNullParameter(roomTypeCode, "roomTypeCode");
        Intrinsics.checkNotNullParameter(neighborhood, "neighborhood");
        Intrinsics.checkNotNullParameter(bedTypes, "bedTypes");
        return new HotelOffer(id4, name, englishName, shortDescription, regionId, address, starRating, averageReview, reviewCount, recommendationPercentage, thumbnailUrl, thumbnailUrlRoot, roomRatePlanDescription, roomLongDescription, ratePlanCode, roomTypeCode, vip, isGTTEligible, neighborhood, roomAmenities, bedTypes, roomsLeft, referenceBasePrice, referenceTaxesAndFees, referenceTotalPrice, checkInDate, checkOutDate, nights, avgReferencePricePerNight, rateRuleId, promotion, inventoryType, threePI, featuredAmenities, amenityMessages, mandatoryFees, memberDeal, sourceTypeRestricted, sameDayDRR, cancellationPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelOffer)) {
            return false;
        }
        HotelOffer hotelOffer = (HotelOffer) other;
        return Intrinsics.m123810e(this.id, hotelOffer.id) && Intrinsics.m123810e(this.name, hotelOffer.name) && Intrinsics.m123810e(this.englishName, hotelOffer.englishName) && Intrinsics.m123810e(this.shortDescription, hotelOffer.shortDescription) && this.regionId == hotelOffer.regionId && Intrinsics.m123810e(this.address, hotelOffer.address) && Double.compare(this.starRating, hotelOffer.starRating) == 0 && Float.compare(this.averageReview, hotelOffer.averageReview) == 0 && this.reviewCount == hotelOffer.reviewCount && Float.compare(this.recommendationPercentage, hotelOffer.recommendationPercentage) == 0 && Intrinsics.m123810e(this.thumbnailUrl, hotelOffer.thumbnailUrl) && Intrinsics.m123810e(this.thumbnailUrlRoot, hotelOffer.thumbnailUrlRoot) && Intrinsics.m123810e(this.roomRatePlanDescription, hotelOffer.roomRatePlanDescription) && Intrinsics.m123810e(this.roomLongDescription, hotelOffer.roomLongDescription) && Intrinsics.m123810e(this.ratePlanCode, hotelOffer.ratePlanCode) && Intrinsics.m123810e(this.roomTypeCode, hotelOffer.roomTypeCode) && this.vip == hotelOffer.vip && this.isGTTEligible == hotelOffer.isGTTEligible && Intrinsics.m123810e(this.neighborhood, hotelOffer.neighborhood) && Intrinsics.m123810e(this.roomAmenities, hotelOffer.roomAmenities) && Intrinsics.m123810e(this.bedTypes, hotelOffer.bedTypes) && this.roomsLeft == hotelOffer.roomsLeft && Intrinsics.m123810e(this.referenceBasePrice, hotelOffer.referenceBasePrice) && Intrinsics.m123810e(this.referenceTaxesAndFees, hotelOffer.referenceTaxesAndFees) && Intrinsics.m123810e(this.referenceTotalPrice, hotelOffer.referenceTotalPrice) && Intrinsics.m123810e(this.checkInDate, hotelOffer.checkInDate) && Intrinsics.m123810e(this.checkOutDate, hotelOffer.checkOutDate) && this.nights == hotelOffer.nights && Intrinsics.m123810e(this.avgReferencePricePerNight, hotelOffer.avgReferencePricePerNight) && this.rateRuleId == hotelOffer.rateRuleId && Intrinsics.m123810e(this.promotion, hotelOffer.promotion) && Intrinsics.m123810e(this.inventoryType, hotelOffer.inventoryType) && this.threePI == hotelOffer.threePI && Intrinsics.m123810e(this.featuredAmenities, hotelOffer.featuredAmenities) && Intrinsics.m123810e(this.amenityMessages, hotelOffer.amenityMessages) && Intrinsics.m123810e(this.mandatoryFees, hotelOffer.mandatoryFees) && this.memberDeal == hotelOffer.memberDeal && this.sourceTypeRestricted == hotelOffer.sourceTypeRestricted && this.sameDayDRR == hotelOffer.sameDayDRR && Intrinsics.m123810e(this.cancellationPolicy, hotelOffer.cancellationPolicy);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final List<AmenityMessage> getAmenityMessages() {
        return this.amenityMessages;
    }

    public final float getAverageReview() {
        return this.averageReview;
    }

    public final Price getAvgReferencePricePerNight() {
        return this.avgReferencePricePerNight;
    }

    @NotNull
    public final List<Amenity> getBedTypes() {
        return this.bedTypes;
    }

    public final CancellationPolicy getCancellationPolicy() {
        return this.cancellationPolicy;
    }

    public final String getCheckInDate() {
        return this.checkInDate;
    }

    public final String getCheckOutDate() {
        return this.checkOutDate;
    }

    @NotNull
    public final String getEnglishName() {
        return this.englishName;
    }

    public final List<String> getFeaturedAmenities() {
        return this.featuredAmenities;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getInventoryType() {
        return this.inventoryType;
    }

    public final MandatoryFees getMandatoryFees() {
        return this.mandatoryFees;
    }

    public final boolean getMemberDeal() {
        return this.memberDeal;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNeighborhood() {
        return this.neighborhood;
    }

    public final int getNights() {
        return this.nights;
    }

    public final Promotion getPromotion() {
        return this.promotion;
    }

    @NotNull
    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    public final long getRateRuleId() {
        return this.rateRuleId;
    }

    public final float getRecommendationPercentage() {
        return this.recommendationPercentage;
    }

    public final Price getReferenceBasePrice() {
        return this.referenceBasePrice;
    }

    public final Price getReferenceTaxesAndFees() {
        return this.referenceTaxesAndFees;
    }

    public final Price getReferenceTotalPrice() {
        return this.referenceTotalPrice;
    }

    public final long getRegionId() {
        return this.regionId;
    }

    public final int getReviewCount() {
        return this.reviewCount;
    }

    public final List<Amenity> getRoomAmenities() {
        return this.roomAmenities;
    }

    @NotNull
    public final String getRoomLongDescription() {
        return this.roomLongDescription;
    }

    @NotNull
    public final String getRoomRatePlanDescription() {
        return this.roomRatePlanDescription;
    }

    @NotNull
    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    public final int getRoomsLeft() {
        return this.roomsLeft;
    }

    public final boolean getSameDayDRR() {
        return this.sameDayDRR;
    }

    @NotNull
    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final boolean getSourceTypeRestricted() {
        return this.sourceTypeRestricted;
    }

    public final double getStarRating() {
        return this.starRating;
    }

    public final boolean getThreePI() {
        return this.threePI;
    }

    @NotNull
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final boolean getVip() {
        return this.vip;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.englishName.hashCode()) * 31) + this.shortDescription.hashCode()) * 31) + Long.hashCode(this.regionId)) * 31;
        Address address = this.address;
        int iHashCode2 = (((((((((((iHashCode + (address == null ? 0 : address.hashCode())) * 31) + Double.hashCode(this.starRating)) * 31) + Float.hashCode(this.averageReview)) * 31) + Integer.hashCode(this.reviewCount)) * 31) + Float.hashCode(this.recommendationPercentage)) * 31) + this.thumbnailUrl.hashCode()) * 31;
        String str = this.thumbnailUrlRoot;
        int iHashCode3 = (((((((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.roomRatePlanDescription.hashCode()) * 31) + this.roomLongDescription.hashCode()) * 31) + this.ratePlanCode.hashCode()) * 31) + this.roomTypeCode.hashCode()) * 31) + Boolean.hashCode(this.vip)) * 31) + Boolean.hashCode(this.isGTTEligible)) * 31) + this.neighborhood.hashCode()) * 31;
        List<Amenity> list = this.roomAmenities;
        int iHashCode4 = (((((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.bedTypes.hashCode()) * 31) + Integer.hashCode(this.roomsLeft)) * 31;
        Price price = this.referenceBasePrice;
        int iHashCode5 = (iHashCode4 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.referenceTaxesAndFees;
        int iHashCode6 = (iHashCode5 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Price price3 = this.referenceTotalPrice;
        int iHashCode7 = (iHashCode6 + (price3 == null ? 0 : price3.hashCode())) * 31;
        String str2 = this.checkInDate;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.checkOutDate;
        int iHashCode9 = (((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.nights)) * 31;
        Price price4 = this.avgReferencePricePerNight;
        int iHashCode10 = (((iHashCode9 + (price4 == null ? 0 : price4.hashCode())) * 31) + Long.hashCode(this.rateRuleId)) * 31;
        Promotion promotion = this.promotion;
        int iHashCode11 = (iHashCode10 + (promotion == null ? 0 : promotion.hashCode())) * 31;
        String str4 = this.inventoryType;
        int iHashCode12 = (((iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.threePI)) * 31;
        List<String> list2 = this.featuredAmenities;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AmenityMessage> list3 = this.amenityMessages;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        MandatoryFees mandatoryFees = this.mandatoryFees;
        int iHashCode15 = (((((((iHashCode14 + (mandatoryFees == null ? 0 : mandatoryFees.hashCode())) * 31) + Boolean.hashCode(this.memberDeal)) * 31) + Boolean.hashCode(this.sourceTypeRestricted)) * 31) + Boolean.hashCode(this.sameDayDRR)) * 31;
        CancellationPolicy cancellationPolicy = this.cancellationPolicy;
        return iHashCode15 + (cancellationPolicy != null ? cancellationPolicy.hashCode() : 0);
    }

    public final Money hotelOfferReferenceTotalPrice() {
        Price price = this.referenceTotalPrice;
        if (price != null) {
            return price.toMoney();
        }
        return null;
    }

    public final boolean isGTTEligible() {
        return this.isGTTEligible;
    }

    @NotNull
    public final String thumbnailUrlRoot() {
        String str = this.thumbnailUrlRoot;
        return str == null ? Constants.PACKAGE_HOTEL_IMAGE_URL_PREFIX : str;
    }

    @NotNull
    public String toString() {
        return "HotelOffer(id=" + this.id + ", name=" + this.name + ", englishName=" + this.englishName + ", shortDescription=" + this.shortDescription + ", regionId=" + this.regionId + ", address=" + this.address + ", starRating=" + this.starRating + ", averageReview=" + this.averageReview + ", reviewCount=" + this.reviewCount + ", recommendationPercentage=" + this.recommendationPercentage + ", thumbnailUrl=" + this.thumbnailUrl + ", thumbnailUrlRoot=" + this.thumbnailUrlRoot + ", roomRatePlanDescription=" + this.roomRatePlanDescription + ", roomLongDescription=" + this.roomLongDescription + ", ratePlanCode=" + this.ratePlanCode + ", roomTypeCode=" + this.roomTypeCode + ", vip=" + this.vip + ", isGTTEligible=" + this.isGTTEligible + ", neighborhood=" + this.neighborhood + ", roomAmenities=" + this.roomAmenities + ", bedTypes=" + this.bedTypes + ", roomsLeft=" + this.roomsLeft + ", referenceBasePrice=" + this.referenceBasePrice + ", referenceTaxesAndFees=" + this.referenceTaxesAndFees + ", referenceTotalPrice=" + this.referenceTotalPrice + ", checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ", nights=" + this.nights + ", avgReferencePricePerNight=" + this.avgReferencePricePerNight + ", rateRuleId=" + this.rateRuleId + ", promotion=" + this.promotion + ", inventoryType=" + this.inventoryType + ", threePI=" + this.threePI + ", featuredAmenities=" + this.featuredAmenities + ", amenityMessages=" + this.amenityMessages + ", mandatoryFees=" + this.mandatoryFees + ", memberDeal=" + this.memberDeal + ", sourceTypeRestricted=" + this.sourceTypeRestricted + ", sameDayDRR=" + this.sameDayDRR + ", cancellationPolicy=" + this.cancellationPolicy + ")";
    }
}
