package com.expedia.tempGraphQLDataConverters;

import com.expedia.bookings.apollographql.fragment.ClientSideAnalytics;
import com.expedia.bookings.apollographql.type.AlterMode;
import com.expedia.bookings.apollographql.type.AuthenticationState;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.CoordinatesInput;
import com.expedia.bookings.apollographql.type.DateInput;
import com.expedia.bookings.apollographql.type.DeviceInput;
import com.expedia.bookings.apollographql.type.DeviceType;
import com.expedia.bookings.apollographql.type.InventoryType;
import com.expedia.bookings.apollographql.type.MessageType;
import com.expedia.bookings.apollographql.type.PrivacyTrackingState;
import com.expedia.bookings.apollographql.type.ShoppingPathType;
import com.expedia.bookings.apollographql.type.Theme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.DebugContextInput;
import md0.EnumC49272mm;
import md0.EnumC49889pk;
import md0.ExposureInput;
import md0.IdentityInput;
import md0.ax1;
import md0.jc3;
import md0.mw2;
import md0.p92;
import md0.wn3;
import md0.yf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonGraphQLMapper.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0013\u0010\u0002\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\u0002\u0010\t\u001a\u0011\u0010\u0002\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u0002\u0010\f\u001a\u0013\u0010\u0002\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0013\u0010\u0002\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0002\u0010\u0012\u001a\u0013\u0010\u0002\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0002\u0010\u0015\u001a\u0013\u0010\u0002\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0002\u0010\u0018\u001a\u0013\u0010\u0002\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u0002\u0010\u001b\u001a\u0013\u0010\u0002\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u0002\u0010\u001e\u001a\u0011\u0010\u0002\u001a\u00020 *\u00020\u001f¢\u0006\u0004\b\u0002\u0010!\u001a\u0011\u0010\u0002\u001a\u00020#*\u00020\"¢\u0006\u0004\b\u0002\u0010$\u001a\u0011\u0010\u0002\u001a\u00020\"*\u00020#¢\u0006\u0004\b\u0002\u0010%\u001a\u0011\u0010\u0002\u001a\u00020\n*\u00020\u000b¢\u0006\u0004\b\u0002\u0010&\u001a\u0011\u0010\u0002\u001a\u00020(*\u00020'¢\u0006\u0004\b\u0002\u0010)\u001a\u0011\u0010\u0002\u001a\u00020+*\u00020*¢\u0006\u0004\b\u0002\u0010,\u001a\u0011\u0010\u0002\u001a\u00020.*\u00020-¢\u0006\u0004\b\u0002\u0010/\u001a\u0011\u0010\u0002\u001a\u000201*\u000200¢\u0006\u0004\b\u0002\u00102\u001a\u0011\u0010\u0002\u001a\u000204*\u000203¢\u0006\u0004\b\u0002\u00105¨\u00066"}, m122960d2 = {"Lmd0/u40;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "toMapped", "(Lmd0/u40;)Lcom/expedia/bookings/apollographql/type/ContextInput;", "Lmd0/z00;", "Lcom/expedia/bookings/apollographql/type/ClientInfoInput;", "(Lmd0/z00;)Lcom/expedia/bookings/apollographql/type/ClientInfoInput;", "Lmd0/xd0;", "Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "(Lmd0/xd0;)Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "Lmd0/lw0;", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "(Lmd0/lw0;)Lcom/expedia/bookings/apollographql/type/ExposureInput;", "Lmd0/pk;", "Lcom/expedia/bookings/apollographql/type/AlterMode;", "(Lmd0/pk;)Lcom/expedia/bookings/apollographql/type/AlterMode;", "Lmd0/xf0;", "Lcom/expedia/bookings/apollographql/type/DeviceInput;", "(Lmd0/xf0;)Lcom/expedia/bookings/apollographql/type/DeviceInput;", "Lmd0/yf0;", "Lcom/expedia/bookings/apollographql/type/DeviceType;", "(Lmd0/yf0;)Lcom/expedia/bookings/apollographql/type/DeviceType;", "Lmd0/ck1;", "Lcom/expedia/bookings/apollographql/type/IdentityInput;", "(Lmd0/ck1;)Lcom/expedia/bookings/apollographql/type/IdentityInput;", "Lmd0/mm;", "Lcom/expedia/bookings/apollographql/type/AuthenticationState;", "(Lmd0/mm;)Lcom/expedia/bookings/apollographql/type/AuthenticationState;", "Lmd0/mw2;", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "(Lmd0/mw2;)Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "Lmd0/m50;", "Lcom/expedia/bookings/apollographql/type/CoordinatesInput;", "(Lmd0/m50;)Lcom/expedia/bookings/apollographql/type/CoordinatesInput;", "Lmd0/wn3;", "Lcom/expedia/bookings/apollographql/type/Theme;", "(Lmd0/wn3;)Lcom/expedia/bookings/apollographql/type/Theme;", "(Lcom/expedia/bookings/apollographql/type/Theme;)Lmd0/wn3;", "(Lcom/expedia/bookings/apollographql/type/ExposureInput;)Lmd0/lw0;", "Lmd0/ax1;", "Lcom/expedia/bookings/apollographql/type/InventoryType;", "(Lmd0/ax1;)Lcom/expedia/bookings/apollographql/type/InventoryType;", "Lmd0/jc3;", "Lcom/expedia/bookings/apollographql/type/ShoppingPathType;", "(Lmd0/jc3;)Lcom/expedia/bookings/apollographql/type/ShoppingPathType;", "Lcom/expedia/bookings/apollographql/type/MessageType;", "Lmd0/p92;", "(Lcom/expedia/bookings/apollographql/type/MessageType;)Lmd0/p92;", "Lmd0/fc0;", "Lcom/expedia/bookings/apollographql/type/DateInput;", "(Lmd0/fc0;)Lcom/expedia/bookings/apollographql/type/DateInput;", "Lke/l;", "Lcom/expedia/bookings/apollographql/fragment/ClientSideAnalytics;", "(Lke/l;)Lcom/expedia/bookings/apollographql/fragment/ClientSideAnalytics;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CommonGraphQLMapperKt {
    @NotNull
    public static final ContextInput toMapped(@NotNull md0.ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ClientInfoInput clientInfoInputM146515a = contextInput.m158959c().m146515a();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(clientInfoInputM146515a != null ? toMapped(clientInfoInputM146515a) : null);
        AbstractC46506w0<String> abstractC46506w0M158960d = contextInput.m158960d();
        DebugContextInput debugContextInputM146515a = contextInput.m158961e().m146515a();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(debugContextInputM146515a != null ? toMapped(debugContextInputM146515a) : null);
        DeviceInput mapped = toMapped(contextInput.getDevice());
        AbstractC46506w0<Integer> abstractC46506w0M158963g = contextInput.m158963g();
        AbstractC46506w0<Integer> abstractC46506w0M158968l = contextInput.m158968l();
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(identityInputM146515a != null ? toMapped(identityInputM146515a) : null);
        String locale = contextInput.getLocale();
        mw2 mw2VarM146515a = contextInput.m158966j().m146515a();
        return new ContextInput(abstractC46506w0M146519c, abstractC46506w0M158960d, abstractC46506w0M146519c2, mapped, abstractC46506w0M158963g, abstractC46506w0M146519c3, locale, companion.m146519c(mw2VarM146515a != null ? toMapped(mw2VarM146515a) : null), contextInput.getSiteId(), abstractC46506w0M158968l);
    }

    private static final com.expedia.bookings.apollographql.type.ClientInfoInput toMapped(ClientInfoInput clientInfoInput) {
        return new com.expedia.bookings.apollographql.type.ClientInfoInput(clientInfoInput.getName(), clientInfoInput.m163145b());
    }

    private static final com.expedia.bookings.apollographql.type.DebugContextInput toMapped(DebugContextInput debugContextInput) {
        List<ExposureInput> listM162245c = debugContextInput.m162245c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM162245c, 10));
        Iterator<T> it = listM162245c.iterator();
        while (it.hasNext()) {
            arrayList.add(toMapped((ExposureInput) it.next()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC49889pk enumC49889pkM146515a = debugContextInput.m162246d().m146515a();
        return new com.expedia.bookings.apollographql.type.DebugContextInput(arrayList, companion.m146519c(enumC49889pkM146515a != null ? toMapped(enumC49889pkM146515a) : null));
    }

    @NotNull
    public static final com.expedia.bookings.apollographql.type.ExposureInput toMapped(@NotNull ExposureInput exposureInput) {
        Intrinsics.checkNotNullParameter(exposureInput, "<this>");
        return new com.expedia.bookings.apollographql.type.ExposureInput(exposureInput.getBucket(), exposureInput.getId());
    }

    private static final AlterMode toMapped(EnumC49889pk enumC49889pk) {
        String rawValue = enumC49889pk.getRawValue();
        return Intrinsics.m123810e(rawValue, EnumC49889pk.f197799g.getRawValue()) ? AlterMode.DEBUG : Intrinsics.m123810e(rawValue, EnumC49889pk.f197800h.getRawValue()) ? AlterMode.NONE : Intrinsics.m123810e(rawValue, EnumC49889pk.f197801i.getRawValue()) ? AlterMode.PREVIEW : Intrinsics.m123810e(rawValue, EnumC49889pk.f197802j.getRawValue()) ? AlterMode.RELEASED : AlterMode.UNKNOWN__;
    }

    private static final DeviceInput toMapped(md0.DeviceInput deviceInput) {
        return new DeviceInput(toMapped(deviceInput.getType()));
    }

    private static final DeviceType toMapped(yf0 yf0Var) {
        String rawValue = yf0Var.getRawValue();
        return Intrinsics.m123810e(rawValue, yf0.f206728g.getRawValue()) ? DeviceType.APP_PHONE : Intrinsics.m123810e(rawValue, yf0.f206729h.getRawValue()) ? DeviceType.APP_TABLET : Intrinsics.m123810e(rawValue, yf0.f206730i.getRawValue()) ? DeviceType.CHAT_APP : Intrinsics.m123810e(rawValue, yf0.f206731j.getRawValue()) ? DeviceType.DESKTOP : Intrinsics.m123810e(rawValue, yf0.f206732k.getRawValue()) ? DeviceType.MOBILE_PHONE : Intrinsics.m123810e(rawValue, yf0.f206733l.getRawValue()) ? DeviceType.MOBILE_TABLET : Intrinsics.m123810e(rawValue, yf0.f206734m.getRawValue()) ? DeviceType.VOICE_APP : DeviceType.UNKNOWN__;
    }

    private static final com.expedia.bookings.apollographql.type.IdentityInput toMapped(IdentityInput identityInput) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC49272mm enumC49272mmM146515a = identityInput.m148362a().m146515a();
        return new com.expedia.bookings.apollographql.type.IdentityInput(companion.m146519c(enumC49272mmM146515a != null ? toMapped(enumC49272mmM146515a) : null), identityInput.getDuaid(), identityInput.m148364c(), identityInput.m148365d());
    }

    private static final AuthenticationState toMapped(EnumC49272mm enumC49272mm) {
        String rawValue = enumC49272mm.getRawValue();
        return Intrinsics.m123810e(rawValue, EnumC49272mm.f195809g.getRawValue()) ? AuthenticationState.ANONYMOUS : Intrinsics.m123810e(rawValue, EnumC49272mm.f195810h.getRawValue()) ? AuthenticationState.AUTHENTICATED : Intrinsics.m123810e(rawValue, EnumC49272mm.f195811i.getRawValue()) ? AuthenticationState.IDENTIFIED : AuthenticationState.UNKNOWN__;
    }

    private static final PrivacyTrackingState toMapped(mw2 mw2Var) {
        String rawValue = mw2Var.getRawValue();
        return Intrinsics.m123810e(rawValue, mw2.f196036g.getRawValue()) ? PrivacyTrackingState.CAN_NOT_TRACK : Intrinsics.m123810e(rawValue, mw2.f196037h.getRawValue()) ? PrivacyTrackingState.CAN_TRACK : PrivacyTrackingState.UNKNOWN__;
    }

    @NotNull
    public static final CoordinatesInput toMapped(@NotNull md0.CoordinatesInput coordinatesInput) {
        Intrinsics.checkNotNullParameter(coordinatesInput, "<this>");
        return new CoordinatesInput(coordinatesInput.getLatitude(), coordinatesInput.getLongitude());
    }

    @NotNull
    public static final Theme toMapped(@NotNull wn3 wn3Var) {
        Intrinsics.checkNotNullParameter(wn3Var, "<this>");
        String rawValue = wn3Var.getRawValue();
        return Intrinsics.m123810e(rawValue, wn3.f205540g.getRawValue()) ? Theme.BRAND : Intrinsics.m123810e(rawValue, wn3.f205541h.getRawValue()) ? Theme.BRANDED_DEAL : Intrinsics.m123810e(rawValue, wn3.f205542i.getRawValue()) ? Theme.DEAL_ADD_ON : Intrinsics.m123810e(rawValue, wn3.f205543j.getRawValue()) ? Theme.DEAL_BUNDLED : Intrinsics.m123810e(rawValue, wn3.f205544k.getRawValue()) ? Theme.DEAL_GENERIC : Intrinsics.m123810e(rawValue, wn3.f205545l.getRawValue()) ? Theme.DEAL_MEMBER : Intrinsics.m123810e(rawValue, wn3.f205547n.getRawValue()) ? Theme.FAMILY_FRIENDLY : Intrinsics.m123810e(rawValue, wn3.f205548o.getRawValue()) ? Theme.INFO : Intrinsics.m123810e(rawValue, wn3.f205549p.getRawValue()) ? Theme.LINK : Intrinsics.m123810e(rawValue, wn3.f205550q.getRawValue()) ? Theme.LOYALTY : Intrinsics.m123810e(rawValue, wn3.f205556w.getRawValue()) ? Theme.LOYALTY_HIGH_TIER : Intrinsics.m123810e(rawValue, wn3.f205557x.getRawValue()) ? Theme.LOYALTY_LOW_TIER : Intrinsics.m123810e(rawValue, wn3.f205558y.getRawValue()) ? Theme.LOYALTY_MIDDLE_TIER : Intrinsics.m123810e(rawValue, wn3.f205559z.getRawValue()) ? Theme.NOTIFICATION : Intrinsics.m123810e(rawValue, wn3.f205525B.getRawValue()) ? Theme.SAVED : Intrinsics.m123810e(rawValue, wn3.f205526C.getRawValue()) ? Theme.SPONSORED : Intrinsics.m123810e(rawValue, wn3.f205528E.getRawValue()) ? Theme.SUCCESS : Intrinsics.m123810e(rawValue, wn3.f205529F.getRawValue()) ? Theme.SUCCESS_MEDIUM : Intrinsics.m123810e(rawValue, wn3.f205530G.getRawValue()) ? Theme.SUPPLIER_PROMO : Intrinsics.m123810e(rawValue, wn3.f205531H.getRawValue()) ? Theme.URGENT : Intrinsics.m123810e(rawValue, wn3.f205532I.getRawValue()) ? Theme.VIEWED : Intrinsics.m123810e(rawValue, wn3.f205533J.getRawValue()) ? Theme.VIP : Intrinsics.m123810e(rawValue, wn3.f205534K.getRawValue()) ? Theme.VIP_ACCESS : Theme.UNKNOWN__;
    }

    @NotNull
    public static final wn3 toMapped(@NotNull Theme theme) {
        Intrinsics.checkNotNullParameter(theme, "<this>");
        return wn3.INSTANCE.m161827b(theme.getRawValue());
    }

    @NotNull
    public static final ExposureInput toMapped(@NotNull com.expedia.bookings.apollographql.type.ExposureInput exposureInput) {
        Intrinsics.checkNotNullParameter(exposureInput, "<this>");
        return new ExposureInput(exposureInput.getBucket(), exposureInput.getId());
    }

    @NotNull
    public static final InventoryType toMapped(@NotNull ax1 ax1Var) {
        Intrinsics.checkNotNullParameter(ax1Var, "<this>");
        return InventoryType.INSTANCE.safeValueOf(ax1Var.getRawValue());
    }

    @NotNull
    public static final ShoppingPathType toMapped(@NotNull jc3 jc3Var) {
        Intrinsics.checkNotNullParameter(jc3Var, "<this>");
        return ShoppingPathType.INSTANCE.safeValueOf(jc3Var.getRawValue());
    }

    @NotNull
    public static final p92 toMapped(@NotNull MessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "<this>");
        return p92.INSTANCE.m155480b(messageType.getRawValue());
    }

    @NotNull
    public static final DateInput toMapped(@NotNull md0.DateInput dateInput) {
        Intrinsics.checkNotNullParameter(dateInput, "<this>");
        return new DateInput(dateInput.getDay(), dateInput.getMonth(), dateInput.getYear());
    }

    @NotNull
    public static final ClientSideAnalytics toMapped(@NotNull ke.ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new ClientSideAnalytics(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }
}
