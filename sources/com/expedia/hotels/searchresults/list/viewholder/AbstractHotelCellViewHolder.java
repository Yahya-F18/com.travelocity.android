package com.expedia.hotels.searchresults.list.viewholder;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.searchresults.cell.widget.HotelCellAmenities;
import com.expedia.hotels.searchresults.cell.widget.HotelCellDetail;
import com.expedia.hotels.searchresults.cell.widget.HotelCellNameStarAmenityDistance;
import com.expedia.hotels.searchresults.cell.widget.HotelCellPrice;
import com.expedia.hotels.searchresults.infoDialog.HotelInfoDialog;
import com.p063eg.android.p064ui.components.TextView;
import com.squareup.picasso.C20383s;
import java.util.List;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: AbstractHotelCellViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0004*\u0004ì\u0001ï\u0001\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J%\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010&\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0004¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010$H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011H\u0007¢\u0006\u0004\b,\u0010\u0014J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\nH\u0004¢\u0006\u0004\b.\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\f068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R%\u0010=\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\u001c0\u001c0;8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R%\u0010A\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\u001c0\u001c0;8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010@R%\u0010C\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010!0!0;8\u0006¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@R%\u0010E\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010!0!0;8\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@R%\u0010G\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010!0!0;8\u0006¢\u0006\f\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@R%\u0010I\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\u00110\u00110;8\u0006¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@R%\u0010K\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\u00110\u00110;8\u0006¢\u0006\f\n\u0004\bK\u0010>\u001a\u0004\bL\u0010@R%\u0010N\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010M0M0;8\u0006¢\u0006\f\n\u0004\bN\u0010>\u001a\u0004\bO\u0010@R\u001f\u0010Q\u001a\n <*\u0004\u0018\u00010P0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^R\u0017\u0010a\u001a\u00020`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010W\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010W\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010W\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010W\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bz\u0010W\u001a\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020~8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010W\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010W\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008c\u0001\u001a\u00030\u0088\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0001\u0010W\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u008f\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010W\u001a\u0005\b\u008e\u0001\u0010YR \u0010\u0094\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010W\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R \u0010\u0097\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0095\u0001\u0010W\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R\u001e\u0010\u009a\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010W\u001a\u0005\b\u0099\u0001\u0010YR\u001e\u0010\u009d\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010W\u001a\u0005\b\u009c\u0001\u0010YR\u001e\u0010 \u0001\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010W\u001a\u0005\b\u009f\u0001\u0010YR\u001f\u0010¤\u0001\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¡\u0001\u0010W\u001a\u0006\b¢\u0001\u0010£\u0001R\u001f\u0010§\u0001\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¥\u0001\u0010W\u001a\u0006\b¦\u0001\u0010£\u0001R\u001e\u0010ª\u0001\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010W\u001a\u0005\b©\u0001\u0010YR\u001e\u0010\u00ad\u0001\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b«\u0001\u0010W\u001a\u0005\b¬\u0001\u0010YR\u001e\u0010°\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b®\u0001\u0010W\u001a\u0005\b¯\u0001\u0010dR\u001e\u0010³\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b±\u0001\u0010W\u001a\u0005\b²\u0001\u0010dR\u001e\u0010¶\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b´\u0001\u0010W\u001a\u0005\bµ\u0001\u0010YR \u0010¹\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b·\u0001\u0010W\u001a\u0006\b¸\u0001\u0010\u0093\u0001R \u0010¾\u0001\u001a\u00030º\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b»\u0001\u0010W\u001a\u0006\b¼\u0001\u0010½\u0001R \u0010Á\u0001\u001a\u00030º\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¿\u0001\u0010W\u001a\u0006\bÀ\u0001\u0010½\u0001R\u001e\u0010Ä\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÂ\u0001\u0010W\u001a\u0005\bÃ\u0001\u0010YR \u0010É\u0001\u001a\u00030Å\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÆ\u0001\u0010W\u001a\u0006\bÇ\u0001\u0010È\u0001R \u0010Î\u0001\u001a\u00030Ê\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bË\u0001\u0010W\u001a\u0006\bÌ\u0001\u0010Í\u0001R \u0010Ñ\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÏ\u0001\u0010W\u001a\u0006\bÐ\u0001\u0010\u0093\u0001R \u0010Ô\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÒ\u0001\u0010W\u001a\u0006\bÓ\u0001\u0010\u0093\u0001R\u001e\u0010×\u0001\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÕ\u0001\u0010W\u001a\u0005\bÖ\u0001\u0010YR \u0010Ú\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bØ\u0001\u0010W\u001a\u0006\bÙ\u0001\u0010\u0093\u0001R \u0010ß\u0001\u001a\u00030Û\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÜ\u0001\u0010W\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001d\u0010á\u0001\u001a\u00030à\u00018\u0006¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001d\u0010è\u0001\u001a\u00030ç\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R\u0018\u0010í\u0001\u001a\u00030ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u0018\u0010ð\u0001\u001a\u00030ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001¨\u0006ò\u0001"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/list/viewholder/AbstractHotelCellViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/ViewGroup;", "root", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "guestRatingFormatter", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;Lcom/expedia/bookings/utils/GuestRatingFormatter;)V", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "hotelMedia", "", "loadBestImageForImageView", "(Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;)V", "onDestroy", "()V", "", "pin", "markPinned", "(Z)V", "recycleImageView", "fallbackMedia", "loadHotelImage", "(Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;)V", "isHotelGuestRatingAvailable", "", "hotelGuestRating", "", "hotelGuestRatingDenominator", "updateHotelGuestRating", "(ZFI)V", "shouldShowEarningMessage", "", GrowthMobileProviderImpl.MESSAGE, "collectStampsMessage", "Landroid/graphics/drawable/Drawable;", "collectStampsMark", "updateEarnPointsMessage", "(ZLjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "token", "updateMiddleOrHighTierMessage", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "includeFontPadding", "setGuestRatingFontPadding", "fallbackImage", "loadFallbackImageForImageView", "Landroid/view/ViewGroup;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "getGuestRatingFormatter", "()Lcom/expedia/bookings/utils/GuestRatingFormatter;", "picassoTag", "Ljava/lang/String;", "Lws3/x;", "onDestroySubject", "Lws3/x;", "getOnDestroySubject", "()Lws3/x;", "Lvt3/b;", "kotlin.jvm.PlatformType", "hotelClickedSubject", "Lvt3/b;", "getHotelClickedSubject", "()Lvt3/b;", "hotelFooterClickedSubject", "getHotelFooterClickedSubject", "favoriteAddedSubject", "getFavoriteAddedSubject", "favoriteRemovedSubject", "getFavoriteRemovedSubject", "franceBreakfastWifiLegalClickedSubject", "getFranceBreakfastWifiLegalClickedSubject", "saveItemToTripToggleSubject", "getSaveItemToTripToggleSubject", "showLoaderSubject", "getShowLoaderSubject", "Lkb2/k2;", "showSnackBarSubject", "getShowSnackBarSubject", "Landroid/content/res/Resources;", "resources", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "Lcom/eg/android/ui/components/TextView;", "pinnedHotelTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPinnedHotelTextView", "()Lcom/eg/android/ui/components/TextView;", "pinnedHotelTextView", "Lcom/expedia/android/design/component/UDSImage;", "propertyImage$delegate", "getPropertyImage", "()Lcom/expedia/android/design/component/UDSImage;", "propertyImage", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "Landroid/widget/RelativeLayout;", "footer$delegate", "getFooter", "()Landroid/widget/RelativeLayout;", "footer", "Lcom/expedia/android/design/component/UDSLink;", "link$delegate", "getLink", "()Lcom/expedia/android/design/component/UDSLink;", "link", "Landroid/widget/FrameLayout;", "favoriteTouchTarget$delegate", "getFavoriteTouchTarget", "()Landroid/widget/FrameLayout;", "favoriteTouchTarget", "Lcom/expedia/bookings/widget/FavoriteIcon;", "favoriteIcon$delegate", "getFavoriteIcon", "()Lcom/expedia/bookings/widget/FavoriteIcon;", "favoriteIcon", "Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavoriteIcon$delegate", "getTripsFavoriteIcon", "()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", "tripsFavoriteIcon", "Lcom/expedia/hotels/searchresults/cell/widget/HotelCellNameStarAmenityDistance;", "hotelNameStarAmenityDistance$delegate", "getHotelNameStarAmenityDistance", "()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellNameStarAmenityDistance;", "hotelNameStarAmenityDistance", "Lcom/expedia/hotels/searchresults/cell/widget/HotelCellPrice;", "hotelPrice$delegate", "getHotelPrice", "()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellPrice;", "hotelPrice", "Lcom/expedia/hotels/searchresults/cell/widget/HotelCellDetail;", "hotelDetail$delegate", "getHotelDetail", "()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellDetail;", "hotelDetail", "topAmenityTextView$delegate", "getTopAmenityTextView", "topAmenityTextView", "Landroid/widget/LinearLayout;", "guestRatingContainer$delegate", "getGuestRatingContainer", "()Landroid/widget/LinearLayout;", "guestRatingContainer", "ratingEarnContainer$delegate", "getRatingEarnContainer", "ratingEarnContainer", "guestRating$delegate", "getGuestRating", "guestRating", "guestRatingRecommendedText$delegate", "getGuestRatingRecommendedText", "guestRatingRecommendedText", "earnPointsMessage$delegate", "getEarnPointsMessage", "earnPointsMessage", "earnPointsMessageContainer$delegate", "getEarnPointsMessageContainer", "()Landroid/view/ViewGroup;", "earnPointsMessageContainer", "exclusiveTierMessageContainer$delegate", "getExclusiveTierMessageContainer", "exclusiveTierMessageContainer", "exclusiveTierMessage$delegate", "getExclusiveTierMessage", "exclusiveTierMessage", "collectStampsLoyaltyMessage$delegate", "getCollectStampsLoyaltyMessage", "collectStampsLoyaltyMessage", "highTierMessageIcon$delegate", "getHighTierMessageIcon", "highTierMessageIcon", "loyaltyIcon$delegate", "getLoyaltyIcon", "loyaltyIcon", "noGuestRating$delegate", "getNoGuestRating", "noGuestRating", "ratingPointsContainer$delegate", "getRatingPointsContainer", "ratingPointsContainer", "Lcom/egcomponents/badge/BadgeWidget;", "primaryBadge$delegate", "getPrimaryBadge", "()Lcom/egcomponents/badge/BadgeWidget;", "primaryBadge", "secondaryBadge$delegate", "getSecondaryBadge", "secondaryBadge", "earnMessagingText$delegate", "getEarnMessagingText", "earnMessagingText", "Landroidx/cardview/widget/CardView;", "cardView$delegate", "getCardView", "()Landroidx/cardview/widget/CardView;", "cardView", "Landroid/view/ViewStub;", "hotelInfoContainer$delegate", "getHotelInfoContainer", "()Landroid/view/ViewStub;", "hotelInfoContainer", "franceBreakfastWifiLegalContainer$delegate", "getFranceBreakfastWifiLegalContainer", "franceBreakfastWifiLegalContainer", "messagesContainer$delegate", "getMessagesContainer", "messagesContainer", "franceBreakfastWifiLegalTextView$delegate", "getFranceBreakfastWifiLegalTextView", "franceBreakfastWifiLegalTextView", "urgentOfferMessageContainer$delegate", "getUrgentOfferMessageContainer", "urgentOfferMessageContainer", "Lcom/expedia/hotels/searchresults/cell/widget/HotelCellAmenities;", "hotelCellAmenities$delegate", "getHotelCellAmenities", "()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellAmenities;", "hotelCellAmenities", "Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialog;", "hotelInfoView", "Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialog;", "getHotelInfoView", "()Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialog;", "fallbackImageMedia", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "Landroidx/appcompat/app/c;", "hotelInfoAlertDialog", "Landroidx/appcompat/app/c;", "getHotelInfoAlertDialog", "()Landroidx/appcompat/app/c;", "com/expedia/hotels/searchresults/list/viewholder/AbstractHotelCellViewHolder$target$1", "target", "Lcom/expedia/hotels/searchresults/list/viewholder/AbstractHotelCellViewHolder$target$1;", "com/expedia/hotels/searchresults/list/viewholder/AbstractHotelCellViewHolder$fallbackTarget$1", "fallbackTarget", "Lcom/expedia/hotels/searchresults/list/viewholder/AbstractHotelCellViewHolder$fallbackTarget$1;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class AbstractHotelCellViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "pinnedHotelTextView", "getPinnedHotelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "propertyImage", "getPropertyImage()Lcom/expedia/android/design/component/UDSImage;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "footer", "getFooter()Landroid/widget/RelativeLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "link", "getLink()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "favoriteTouchTarget", "getFavoriteTouchTarget()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "favoriteIcon", "getFavoriteIcon()Lcom/expedia/bookings/widget/FavoriteIcon;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "tripsFavoriteIcon", "getTripsFavoriteIcon()Lcom/expedia/bookings/androidcommon/trips/TripsFavouriteIcon;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "hotelNameStarAmenityDistance", "getHotelNameStarAmenityDistance()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellNameStarAmenityDistance;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "hotelPrice", "getHotelPrice()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellPrice;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "hotelDetail", "getHotelDetail()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellDetail;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "topAmenityTextView", "getTopAmenityTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "guestRatingContainer", "getGuestRatingContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "ratingEarnContainer", "getRatingEarnContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "guestRating", "getGuestRating()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "guestRatingRecommendedText", "getGuestRatingRecommendedText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "earnPointsMessage", "getEarnPointsMessage()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "earnPointsMessageContainer", "getEarnPointsMessageContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "exclusiveTierMessageContainer", "getExclusiveTierMessageContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "exclusiveTierMessage", "getExclusiveTierMessage()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "collectStampsLoyaltyMessage", "getCollectStampsLoyaltyMessage()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "highTierMessageIcon", "getHighTierMessageIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "loyaltyIcon", "getLoyaltyIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "noGuestRating", "getNoGuestRating()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "ratingPointsContainer", "getRatingPointsContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "primaryBadge", "getPrimaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "secondaryBadge", "getSecondaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "earnMessagingText", "getEarnMessagingText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "cardView", "getCardView()Landroidx/cardview/widget/CardView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "hotelInfoContainer", "getHotelInfoContainer()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "franceBreakfastWifiLegalContainer", "getFranceBreakfastWifiLegalContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "messagesContainer", "getMessagesContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "franceBreakfastWifiLegalTextView", "getFranceBreakfastWifiLegalTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "urgentOfferMessageContainer", "getUrgentOfferMessageContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(AbstractHotelCellViewHolder.class, "hotelCellAmenities", "getHotelCellAmenities()Lcom/expedia/hotels/searchresults/cell/widget/HotelCellAmenities;", 0))};
    public static final int $stable = 8;

    /* renamed from: cardView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cardView;

    /* renamed from: collectStampsLoyaltyMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty collectStampsLoyaltyMessage;

    /* renamed from: earnMessagingText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnMessagingText;

    /* renamed from: earnPointsMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnPointsMessage;

    /* renamed from: earnPointsMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnPointsMessageContainer;

    /* renamed from: exclusiveTierMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty exclusiveTierMessage;

    /* renamed from: exclusiveTierMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty exclusiveTierMessageContainer;
    private HotelMedia fallbackImageMedia;

    @NotNull
    private final AbstractHotelCellViewHolder$fallbackTarget$1 fallbackTarget;

    @NotNull
    private final C78332b<String> favoriteAddedSubject;

    /* renamed from: favoriteIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty favoriteIcon;

    @NotNull
    private final C78332b<String> favoriteRemovedSubject;

    /* renamed from: favoriteTouchTarget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty favoriteTouchTarget;

    /* renamed from: footer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty footer;

    @NotNull
    private final C78332b<String> franceBreakfastWifiLegalClickedSubject;

    /* renamed from: franceBreakfastWifiLegalContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty franceBreakfastWifiLegalContainer;

    /* renamed from: franceBreakfastWifiLegalTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty franceBreakfastWifiLegalTextView;

    /* renamed from: guestRating$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty guestRating;

    /* renamed from: guestRatingContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty guestRatingContainer;

    @NotNull
    private final GuestRatingFormatter guestRatingFormatter;

    /* renamed from: guestRatingRecommendedText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty guestRatingRecommendedText;

    /* renamed from: highTierMessageIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty highTierMessageIcon;

    /* renamed from: hotelCellAmenities$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelCellAmenities;

    @NotNull
    private final C78332b<Integer> hotelClickedSubject;

    /* renamed from: hotelDetail$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelDetail;

    @NotNull
    private final C78332b<Integer> hotelFooterClickedSubject;

    @NotNull
    private final DialogInterfaceC1561c hotelInfoAlertDialog;

    /* renamed from: hotelInfoContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelInfoContainer;

    @NotNull
    private final HotelInfoDialog hotelInfoView;

    /* renamed from: hotelNameStarAmenityDistance$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelNameStarAmenityDistance;

    /* renamed from: hotelPrice$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelPrice;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final ImageView imageView;

    /* renamed from: link$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty link;

    /* renamed from: loyaltyIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyIcon;

    /* renamed from: messagesContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty messagesContainer;

    /* renamed from: noGuestRating$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty noGuestRating;

    @NotNull
    private final InterfaceC80856x<Unit> onDestroySubject;

    @NotNull
    private final String picassoTag;

    /* renamed from: pinnedHotelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pinnedHotelTextView;

    /* renamed from: primaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty primaryBadge;

    /* renamed from: propertyImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty propertyImage;

    /* renamed from: ratingEarnContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty ratingEarnContainer;

    /* renamed from: ratingPointsContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty ratingPointsContainer;
    private final Resources resources;

    @NotNull
    private final ViewGroup root;

    @NotNull
    private final C78332b<Boolean> saveItemToTripToggleSubject;

    /* renamed from: secondaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty secondaryBadge;

    @NotNull
    private final C78332b<Boolean> showLoaderSubject;

    @NotNull
    private final C78332b<TripsViewData> showSnackBarSubject;

    @NotNull
    private final AbstractHotelCellViewHolder$target$1 target;

    /* renamed from: topAmenityTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty topAmenityTextView;

    /* renamed from: tripsFavoriteIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripsFavoriteIcon;

    /* renamed from: urgentOfferMessageContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty urgentOfferMessageContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.expedia.hotels.searchresults.list.viewholder.AbstractHotelCellViewHolder$target$1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.expedia.hotels.searchresults.list.viewholder.AbstractHotelCellViewHolder$fallbackTarget$1] */
    public AbstractHotelCellViewHolder(@NotNull ViewGroup root, @NotNull IHotelTracking hotelTracking, @NotNull GuestRatingFormatter guestRatingFormatter) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(guestRatingFormatter, "guestRatingFormatter");
        this.root = root;
        this.hotelTracking = hotelTracking;
        this.guestRatingFormatter = guestRatingFormatter;
        this.picassoTag = "HOTEL_RESULTS_LIST";
        this.onDestroySubject = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.searchresults.list.viewholder.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractHotelCellViewHolder.onDestroySubject$lambda$0(this.f52816d, (Unit) obj);
            }
        });
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelClickedSubject = c78332bM246056c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelFooterClickedSubject = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.favoriteAddedSubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.favoriteRemovedSubject = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.franceBreakfastWifiLegalClickedSubject = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.saveItemToTripToggleSubject = c78332bM246056c6;
        C78332b<Boolean> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showLoaderSubject = c78332bM246056c7;
        C78332b<TripsViewData> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.showSnackBarSubject = c78332bM246056c8;
        this.resources = root.getResources();
        this.pinnedHotelTextView = KotterKnifeKt.bindView(this, C15181R.id.pinned_hotel_view);
        this.propertyImage = KotterKnifeKt.bindView(this, C15181R.id.propertyImage);
        this.imageView = getPropertyImage().getImageView();
        this.footer = KotterKnifeKt.bindView(this, C15181R.id.footer);
        this.link = KotterKnifeKt.bindView(this, C15181R.id.link);
        this.favoriteTouchTarget = KotterKnifeKt.bindView(this, C15181R.id.hotel_favorite_touch_target);
        this.favoriteIcon = KotterKnifeKt.bindView(this, C15181R.id.hotel_favorite_icon);
        this.tripsFavoriteIcon = KotterKnifeKt.bindView(this, C15181R.id.trips_favorite_icon);
        this.hotelNameStarAmenityDistance = KotterKnifeKt.bindView(this, C15181R.id.hotel_name_star_amenity_distance);
        this.hotelPrice = KotterKnifeKt.bindView(this, C15181R.id.hotel_cell_price);
        this.hotelDetail = KotterKnifeKt.bindView(this, C15181R.id.hotel_cell_top_amenity);
        this.topAmenityTextView = KotterKnifeKt.bindView(this, C15181R.id.top_amenity_text_view);
        this.guestRatingContainer = KotterKnifeKt.bindView(this, C15181R.id.guest_rating_container);
        this.ratingEarnContainer = KotterKnifeKt.bindView(this, C15181R.id.rating_earn_container);
        this.guestRating = KotterKnifeKt.bindView(this, C15181R.id.guest_rating);
        this.guestRatingRecommendedText = KotterKnifeKt.bindView(this, C15181R.id.guest_rating_recommended_text);
        this.earnPointsMessage = KotterKnifeKt.bindView(this, C15181R.id.earn_messaging_text);
        this.earnPointsMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.earn_message_container);
        this.exclusiveTierMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.exclusive_tier_message_container);
        this.exclusiveTierMessage = KotterKnifeKt.bindView(this, C15181R.id.exclusive_tier_message);
        this.collectStampsLoyaltyMessage = KotterKnifeKt.bindView(this, C15181R.id.collect_stamps_loyalty_message);
        this.highTierMessageIcon = KotterKnifeKt.bindView(this, C15181R.id.exclusive_tier_icon);
        this.loyaltyIcon = KotterKnifeKt.bindView(this, C15181R.id.loyalty_message_icon);
        this.noGuestRating = KotterKnifeKt.bindView(this, C15181R.id.no_guest_rating);
        this.ratingPointsContainer = KotterKnifeKt.bindView(this, C15181R.id.rating_earn_container);
        this.primaryBadge = KotterKnifeKt.bindView(this, C15181R.id.primary_badge);
        this.secondaryBadge = KotterKnifeKt.bindView(this, C15181R.id.secondary_badge);
        this.earnMessagingText = KotterKnifeKt.bindView(this, C15181R.id.earn_messaging);
        this.cardView = KotterKnifeKt.bindView(this, C15181R.id.card_view);
        this.hotelInfoContainer = KotterKnifeKt.bindView(this, C15181R.id.package_hotel_info_stub);
        this.franceBreakfastWifiLegalContainer = KotterKnifeKt.bindView(this, C15181R.id.france_breakfast_wifi_legal_container);
        this.messagesContainer = KotterKnifeKt.bindView(this, C15181R.id.messages_container);
        this.franceBreakfastWifiLegalTextView = KotterKnifeKt.bindView(this, C15181R.id.france_breakfast_wifi_legal_text_view);
        this.urgentOfferMessageContainer = KotterKnifeKt.bindView(this, C15181R.id.urgent_offer_message_container);
        this.hotelCellAmenities = KotterKnifeKt.bindView(this, C15181R.id.hotel_cell_amenities);
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HotelInfoDialog hotelInfoDialog = new HotelInfoDialog(context, null);
        this.hotelInfoView = hotelInfoDialog;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(itemView, new Function1() { // from class: com.expedia.hotels.searchresults.list.viewholder.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractHotelCellViewHolder._init_$lambda$1(this.f52817d, (View) obj);
            }
        });
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context2);
        uDSAlertDialogBuilder.setView((View) hotelInfoDialog);
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) root.getContext().getString(C10001R.string.DONE), new DialogInterface.OnClickListener() { // from class: com.expedia.hotels.searchresults.list.viewholder.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        this.hotelInfoAlertDialog = dialogInterfaceC1561cCreate;
        this.target = new PicassoTarget() { // from class: com.expedia.hotels.searchresults.list.viewholder.AbstractHotelCellViewHolder$target$1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                HotelMedia hotelMedia = this.this$0.fallbackImageMedia;
                if (hotelMedia != null) {
                    this.this$0.loadFallbackImageForImageView(hotelMedia);
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                this.this$0.getImageView().setImageBitmap(bitmap);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                super.onPrepareLoad(placeHolderDrawable);
                this.this$0.getImageView().setImageDrawable(placeHolderDrawable);
            }
        };
        this.fallbackTarget = new PicassoTarget() { // from class: com.expedia.hotels.searchresults.list.viewholder.AbstractHotelCellViewHolder$fallbackTarget$1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                if (errorDrawable != null) {
                    this.this$0.getImageView().setImageDrawable(errorDrawable);
                }
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                this.this$0.getImageView().setImageBitmap(bitmap);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                super.onPrepareLoad(placeHolderDrawable);
                this.this$0.getImageView().setImageDrawable(placeHolderDrawable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(AbstractHotelCellViewHolder abstractHotelCellViewHolder, View view) {
        abstractHotelCellViewHolder.hotelClickedSubject.onNext(Integer.valueOf(abstractHotelCellViewHolder.getBindingAdapterPosition()));
        return Unit.f159932a;
    }

    private final TextView getCollectStampsLoyaltyMessage() {
        return (TextView) this.collectStampsLoyaltyMessage.getValue(this, $$delegatedProperties[19]);
    }

    private final TextView getEarnPointsMessage() {
        return (TextView) this.earnPointsMessage.getValue(this, $$delegatedProperties[15]);
    }

    private final ViewGroup getEarnPointsMessageContainer() {
        return (ViewGroup) this.earnPointsMessageContainer.getValue(this, $$delegatedProperties[16]);
    }

    private final TextView getExclusiveTierMessage() {
        return (TextView) this.exclusiveTierMessage.getValue(this, $$delegatedProperties[18]);
    }

    private final ViewGroup getExclusiveTierMessageContainer() {
        return (ViewGroup) this.exclusiveTierMessageContainer.getValue(this, $$delegatedProperties[17]);
    }

    private final ImageView getHighTierMessageIcon() {
        return (ImageView) this.highTierMessageIcon.getValue(this, $$delegatedProperties[20]);
    }

    private final ImageView getLoyaltyIcon() {
        return (ImageView) this.loyaltyIcon.getValue(this, $$delegatedProperties[21]);
    }

    private final void loadBestImageForImageView(HotelMedia hotelMedia) {
        List<String> bestUrls = hotelMedia.getBestUrls(this.imageView.getWidth() / 2);
        PicassoHelper.Builder builder = new PicassoHelper.Builder(this.itemView.getContext());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.setPlaceholder(new UDSImageMissingDrawable(context)).setCacheEnabled(false).setTarget(this.target).setTag(this.picassoTag).build().load(bestUrls);
    }

    public static /* synthetic */ void loadHotelImage$default(AbstractHotelCellViewHolder abstractHotelCellViewHolder, HotelMedia hotelMedia, HotelMedia hotelMedia2, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadHotelImage");
        }
        if ((i14 & 2) != 0) {
            hotelMedia2 = null;
        }
        abstractHotelCellViewHolder.loadHotelImage(hotelMedia, hotelMedia2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadHotelImage$lambda$4(AbstractHotelCellViewHolder abstractHotelCellViewHolder, HotelMedia hotelMedia, Ref.ObjectRef objectRef, View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
        Intrinsics.m123812g(hotelMedia);
        abstractHotelCellViewHolder.loadBestImageForImageView(hotelMedia);
        abstractHotelCellViewHolder.imageView.removeOnLayoutChangeListener((View.OnLayoutChangeListener) objectRef.f160328d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDestroySubject$lambda$0(AbstractHotelCellViewHolder abstractHotelCellViewHolder, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractHotelCellViewHolder.onDestroy();
        return Unit.f159932a;
    }

    public static /* synthetic */ void updateHotelGuestRating$default(AbstractHotelCellViewHolder abstractHotelCellViewHolder, boolean z14, float f14, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateHotelGuestRating");
        }
        if ((i15 & 4) != 0) {
            i14 = abstractHotelCellViewHolder.guestRatingFormatter.getMaxRating();
        }
        abstractHotelCellViewHolder.updateHotelGuestRating(z14, f14, i14);
    }

    @NotNull
    public final CardView getCardView() {
        return (CardView) this.cardView.getValue(this, $$delegatedProperties[27]);
    }

    @NotNull
    public final TextView getEarnMessagingText() {
        return (TextView) this.earnMessagingText.getValue(this, $$delegatedProperties[26]);
    }

    @NotNull
    public final C78332b<String> getFavoriteAddedSubject() {
        return this.favoriteAddedSubject;
    }

    @NotNull
    public final FavoriteIcon getFavoriteIcon() {
        return (FavoriteIcon) this.favoriteIcon.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final C78332b<String> getFavoriteRemovedSubject() {
        return this.favoriteRemovedSubject;
    }

    @NotNull
    public final FrameLayout getFavoriteTouchTarget() {
        return (FrameLayout) this.favoriteTouchTarget.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final RelativeLayout getFooter() {
        return (RelativeLayout) this.footer.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final C78332b<String> getFranceBreakfastWifiLegalClickedSubject() {
        return this.franceBreakfastWifiLegalClickedSubject;
    }

    @NotNull
    public final LinearLayout getFranceBreakfastWifiLegalContainer() {
        return (LinearLayout) this.franceBreakfastWifiLegalContainer.getValue(this, $$delegatedProperties[29]);
    }

    @NotNull
    public final TextView getFranceBreakfastWifiLegalTextView() {
        return (TextView) this.franceBreakfastWifiLegalTextView.getValue(this, $$delegatedProperties[31]);
    }

    @NotNull
    public final TextView getGuestRating() {
        return (TextView) this.guestRating.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final LinearLayout getGuestRatingContainer() {
        return (LinearLayout) this.guestRatingContainer.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final GuestRatingFormatter getGuestRatingFormatter() {
        return this.guestRatingFormatter;
    }

    @NotNull
    public final TextView getGuestRatingRecommendedText() {
        return (TextView) this.guestRatingRecommendedText.getValue(this, $$delegatedProperties[14]);
    }

    @NotNull
    public final HotelCellAmenities getHotelCellAmenities() {
        return (HotelCellAmenities) this.hotelCellAmenities.getValue(this, $$delegatedProperties[33]);
    }

    @NotNull
    public final C78332b<Integer> getHotelClickedSubject() {
        return this.hotelClickedSubject;
    }

    @NotNull
    public final HotelCellDetail getHotelDetail() {
        return (HotelCellDetail) this.hotelDetail.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final C78332b<Integer> getHotelFooterClickedSubject() {
        return this.hotelFooterClickedSubject;
    }

    @NotNull
    public final DialogInterfaceC1561c getHotelInfoAlertDialog() {
        return this.hotelInfoAlertDialog;
    }

    @NotNull
    public final ViewStub getHotelInfoContainer() {
        return (ViewStub) this.hotelInfoContainer.getValue(this, $$delegatedProperties[28]);
    }

    @NotNull
    public final HotelInfoDialog getHotelInfoView() {
        return this.hotelInfoView;
    }

    @NotNull
    public final HotelCellNameStarAmenityDistance getHotelNameStarAmenityDistance() {
        return (HotelCellNameStarAmenityDistance) this.hotelNameStarAmenityDistance.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final HotelCellPrice getHotelPrice() {
        return (HotelCellPrice) this.hotelPrice.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final ImageView getImageView() {
        return this.imageView;
    }

    @NotNull
    public final UDSLink getLink() {
        return (UDSLink) this.link.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final LinearLayout getMessagesContainer() {
        return (LinearLayout) this.messagesContainer.getValue(this, $$delegatedProperties[30]);
    }

    @NotNull
    public final TextView getNoGuestRating() {
        return (TextView) this.noGuestRating.getValue(this, $$delegatedProperties[22]);
    }

    @NotNull
    public final InterfaceC80856x<Unit> getOnDestroySubject() {
        return this.onDestroySubject;
    }

    @NotNull
    public final TextView getPinnedHotelTextView() {
        return (TextView) this.pinnedHotelTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final BadgeWidget getPrimaryBadge() {
        return (BadgeWidget) this.primaryBadge.getValue(this, $$delegatedProperties[24]);
    }

    @NotNull
    public final UDSImage getPropertyImage() {
        return (UDSImage) this.propertyImage.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LinearLayout getRatingEarnContainer() {
        return (LinearLayout) this.ratingEarnContainer.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final LinearLayout getRatingPointsContainer() {
        return (LinearLayout) this.ratingPointsContainer.getValue(this, $$delegatedProperties[23]);
    }

    public final Resources getResources() {
        return this.resources;
    }

    @NotNull
    public final C78332b<Boolean> getSaveItemToTripToggleSubject() {
        return this.saveItemToTripToggleSubject;
    }

    @NotNull
    public final BadgeWidget getSecondaryBadge() {
        return (BadgeWidget) this.secondaryBadge.getValue(this, $$delegatedProperties[25]);
    }

    @NotNull
    public final C78332b<Boolean> getShowLoaderSubject() {
        return this.showLoaderSubject;
    }

    @NotNull
    public final C78332b<TripsViewData> getShowSnackBarSubject() {
        return this.showSnackBarSubject;
    }

    @NotNull
    public final TextView getTopAmenityTextView() {
        return (TextView) this.topAmenityTextView.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final TripsFavouriteIcon getTripsFavoriteIcon() {
        return (TripsFavouriteIcon) this.tripsFavoriteIcon.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final LinearLayout getUrgentOfferMessageContainer() {
        return (LinearLayout) this.urgentOfferMessageContainer.getValue(this, $$delegatedProperties[32]);
    }

    public final void loadFallbackImageForImageView(@NotNull HotelMedia fallbackImage) {
        Intrinsics.checkNotNullParameter(fallbackImage, "fallbackImage");
        PicassoHelper.Builder builder = new PicassoHelper.Builder(this.itemView.getContext());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.setPlaceholder(new UDSImageMissingDrawable(context)).setCacheEnabled(false).setTarget(this.fallbackTarget).setTag(this.picassoTag).build().load(fallbackImage.getBestUrls(this.imageView.getWidth() / 2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.expedia.hotels.searchresults.list.viewholder.d] */
    public final void loadHotelImage(final HotelMedia hotelMedia, HotelMedia fallbackMedia) {
        this.fallbackImageMedia = fallbackMedia;
        String initialUrl = hotelMedia != null ? hotelMedia.getInitialUrl() : null;
        if (initialUrl == null || StringsKt.m130339n0(initialUrl)) {
            ImageView imageView = this.imageView;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(new UDSImageMissingDrawable(context));
            return;
        }
        if (this.imageView.getWidth() != 0) {
            Intrinsics.m123812g(hotelMedia);
            loadBestImageForImageView(hotelMedia);
        } else {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r04 = new View.OnLayoutChangeListener() { // from class: com.expedia.hotels.searchresults.list.viewholder.d
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
                    AbstractHotelCellViewHolder.loadHotelImage$lambda$4(this.f52818d, hotelMedia, objectRef, view, i14, i15, i16, i17, i18, i19, i24, i25);
                }
            };
            objectRef.f160328d = r04;
            this.imageView.addOnLayoutChangeListener((View.OnLayoutChangeListener) r04);
        }
    }

    public final void markPinned(boolean pin) {
        ViewExtensionsKt.setVisibility(getPinnedHotelTextView(), pin);
        if (pin) {
            this.hotelTracking.trackPinnedHsrShown();
        }
    }

    public void onDestroy() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewOnClickExtensionsKt.clearOnClickListener(itemView);
    }

    public final void recycleImageView() {
        this.imageView.setImageDrawable(null);
    }

    public final void setGuestRatingFontPadding(boolean includeFontPadding) {
        getGuestRating().setIncludeFontPadding(includeFontPadding);
        getGuestRatingRecommendedText().setIncludeFontPadding(includeFontPadding);
        getNoGuestRating().setIncludeFontPadding(includeFontPadding);
    }

    public final void updateEarnPointsMessage(boolean shouldShowEarningMessage, String message, String collectStampsMessage, Drawable collectStampsMark) {
        if (shouldShowEarningMessage && message != null && message.length() != 0) {
            getEarnPointsMessageContainer().setVisibility(0);
            TextViewExtensionsKt.setTextAndVisibility(getEarnPointsMessage(), message);
        } else {
            if (getEarnPointsMessage().getVisibility() == 0 || collectStampsMessage == null || collectStampsMessage.length() == 0) {
                getEarnPointsMessageContainer().setVisibility(8);
                return;
            }
            getEarnPointsMessageContainer().setVisibility(0);
            TextViewExtensionsKt.setTextAndVisibility(getCollectStampsLoyaltyMessage(), collectStampsMessage);
            getLoyaltyIcon().setImageDrawable(collectStampsMark);
        }
    }

    public final void updateHotelGuestRating(boolean isHotelGuestRatingAvailable, float hotelGuestRating, int hotelGuestRatingDenominator) {
        if (isHotelGuestRatingAvailable) {
            getGuestRating().setText(this.guestRatingFormatter.getFormattedRating(hotelGuestRating));
            getGuestRatingRecommendedText().setText(this.guestRatingFormatter.getOutOfMaximumRecommendText(hotelGuestRating, hotelGuestRatingDenominator));
        }
        ViewExtensionsKt.setVisibility(getGuestRating(), isHotelGuestRatingAvailable);
        ViewExtensionsKt.setVisibility(getGuestRatingRecommendedText(), isHotelGuestRatingAvailable);
        TextViewExtensionsKt.setInverseVisibility(getNoGuestRating(), isHotelGuestRatingAvailable);
    }

    public final void updateMiddleOrHighTierMessage(String message, Drawable token) {
        if (message == null || message.length() == 0) {
            return;
        }
        getExclusiveTierMessageContainer().setVisibility(0);
        TextViewExtensionsKt.setTextAndVisibility(getExclusiveTierMessage(), message);
        getHighTierMessageIcon().setImageDrawable(token);
    }
}
