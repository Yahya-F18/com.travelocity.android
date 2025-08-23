package com.expedia.bookings.packages.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.multiitem.BundleSearchResponse;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.enums.BundleWidgetStep;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.packages.util.Package3PIAndMultiSourceUtil;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesOmnitureTracking.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bV\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b'\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^J\u001a\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020\u00052\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0006\u0010a\u001a\u00020\\J\u0016\u0010b\u001a\u00020\\2\u0006\u0010c\u001a\u00020d2\u0006\u0010]\u001a\u00020^J\u0016\u0010e\u001a\u00020\\2\u0006\u0010c\u001a\u00020d2\u0006\u0010]\u001a\u00020^J\u0006\u0010f\u001a\u00020\\J\u0006\u0010g\u001a\u00020\\J\u0006\u0010h\u001a\u00020\\J\u000e\u0010i\u001a\u00020\\2\u0006\u0010j\u001a\u00020kJ\u0006\u0010l\u001a\u00020\\J\u0006\u0010m\u001a\u00020\\J\u0006\u0010n\u001a\u00020\\J\u0006\u0010o\u001a\u00020\\J\u0010\u0010p\u001a\u00020\\2\u0006\u0010q\u001a\u00020\u0005H\u0002J\u000e\u0010r\u001a\u00020\\2\u0006\u0010s\u001a\u00020\u0005J\u000e\u0010t\u001a\u00020\\2\u0006\u0010]\u001a\u00020^J\u000e\u0010u\u001a\u00020\\2\u0006\u0010]\u001a\u00020^J\u0016\u0010v\u001a\u00020\\2\u0006\u0010w\u001a\u00020x2\u0006\u0010]\u001a\u00020^J\u0016\u0010y\u001a\u00020k2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020|0{H\u0002J\u0016\u0010}\u001a\u00020\u00052\f\u0010z\u001a\b\u0012\u0004\u0012\u00020|0{H\u0002J&\u0010~\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010|\u0012\u0006\u0012\u0004\u0018\u00010|0\u007f2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020|0{H\u0002J\u0007\u0010\u0080\u0001\u001a\u00020\\J\u0010\u0010\u0081\u0001\u001a\u00020\\2\u0007\u0010\u0082\u0001\u001a\u00020kJ\u0007\u0010\u0083\u0001\u001a\u00020\\J\u0007\u0010\u0084\u0001\u001a\u00020\\J\u0007\u0010\u0085\u0001\u001a\u00020\\J\u0007\u0010\u0086\u0001\u001a\u00020\\J\u001c\u0010\u0087\u0001\u001a\u00020\\2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\t\b\u0002\u0010\u008a\u0001\u001a\u00020kJ\u0007\u0010\u008b\u0001\u001a\u00020\\J\u0010\u0010\u008c\u0001\u001a\u00020\\2\u0007\u0010\u008d\u0001\u001a\u00020kJ\u0007\u0010\u008e\u0001\u001a\u00020\\J4\u0010\u008f\u0001\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\t\b\u0002\u0010\u0090\u0001\u001a\u00020k2\u000b\b\u0002\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005J\u0019\u0010\u0093\u0001\u001a\u00020\\2\u0007\u0010\u0094\u0001\u001a\u00020\u00052\u0007\u0010\u0095\u0001\u001a\u00020kJ\u0007\u0010\u0096\u0001\u001a\u00020\\J\u0011\u0010\u0097\u0001\u001a\u00020\\2\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001J\u0010\u0010\u009a\u0001\u001a\u00020\\2\u0007\u0010\u009b\u0001\u001a\u00020\u0005J\u0010\u0010\u009c\u0001\u001a\u00020\\2\u0007\u0010\u009d\u0001\u001a\u00020\u0005J\u0007\u0010\u009e\u0001\u001a\u00020\\J\u0007\u0010\u009f\u0001\u001a\u00020\\J\u0010\u0010 \u0001\u001a\u00020\\2\u0007\u0010¡\u0001\u001a\u00020\u0005J\u0007\u0010¢\u0001\u001a\u00020\\J\u0007\u0010£\u0001\u001a\u00020\\J\u0007\u0010¤\u0001\u001a\u00020\\J\u0010\u0010¥\u0001\u001a\u00020\\2\u0007\u0010¦\u0001\u001a\u00020kJ\u0007\u0010§\u0001\u001a\u00020\\J\u0007\u0010¨\u0001\u001a\u00020\\J\u0011\u0010©\u0001\u001a\u00020\\2\b\u0010ª\u0001\u001a\u00030«\u0001J\u0007\u0010¬\u0001\u001a\u00020\\J\u0010\u0010\u00ad\u0001\u001a\u00020\\2\u0007\u0010®\u0001\u001a\u00020\u0005J\u0007\u0010¯\u0001\u001a\u00020\\J\u0007\u0010°\u0001\u001a\u00020\\J\u0007\u0010±\u0001\u001a\u00020\\J\u0007\u0010²\u0001\u001a\u00020\\J\u0007\u0010³\u0001\u001a\u00020\\J\u0007\u0010´\u0001\u001a\u00020\\J\u0010\u0010µ\u0001\u001a\u00020\\2\u0007\u0010¶\u0001\u001a\u00020\u0005J\u000f\u0010·\u0001\u001a\u00020\\2\u0006\u0010s\u001a\u00020\u0005J\u0007\u0010¸\u0001\u001a\u00020\\J\u0010\u0010¹\u0001\u001a\u00020\\2\u0007\u0010º\u0001\u001a\u00020\u0005J\u0011\u0010»\u0001\u001a\u00020\\2\b\u0010¼\u0001\u001a\u00030«\u0001J\u0007\u0010½\u0001\u001a\u00020\\J\u0007\u0010¾\u0001\u001a\u00020\\J\u0007\u0010¿\u0001\u001a\u00020\\J\u0007\u0010À\u0001\u001a\u00020\\J\u0010\u0010Á\u0001\u001a\u00020\\2\u0007\u0010Â\u0001\u001a\u00020\u0005J\u0007\u0010Ã\u0001\u001a\u00020\\J\u001b\u0010Ä\u0001\u001a\u00020\\2\u0006\u0010`\u001a\u00020\u00052\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u001e\u0010Å\u0001\u001a\u00030Æ\u00012\u0006\u0010`\u001a\u00020\u00052\n\b\u0002\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0007\u0010Ç\u0001\u001a\u00020\\J\u0007\u0010È\u0001\u001a\u00020\\J\u0010\u0010É\u0001\u001a\u00020\\2\u0007\u0010Ê\u0001\u001a\u00020\u0005J\u0010\u0010Ë\u0001\u001a\u00020\\2\u0007\u0010Ì\u0001\u001a\u00020\u0005J\u0010\u0010Í\u0001\u001a\u00020\\2\u0007\u0010Î\u0001\u001a\u00020\u0005J\u0011\u0010Ï\u0001\u001a\u00020\\2\b\u0010Ð\u0001\u001a\u00030«\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\\2\b\u0010Ð\u0001\u001a\u00030«\u0001J\u0010\u0010Ò\u0001\u001a\u00020\\2\u0007\u0010Ó\u0001\u001a\u00020kJ$\u0010Ô\u0001\u001a\u00020\\2\u0007\u0010Ó\u0001\u001a\u00020k2\b\u0010Õ\u0001\u001a\u00030«\u00012\b\u0010Ö\u0001\u001a\u00030«\u0001J\u0010\u0010×\u0001\u001a\u00020\\2\u0007\u0010Ó\u0001\u001a\u00020kJ\u0010\u0010Ø\u0001\u001a\u00020\\2\u0007\u0010Ù\u0001\u001a\u00020kJ\u0007\u0010Ú\u0001\u001a\u00020\\J\"\u0010Û\u0001\u001a\u00020\\2\u0007\u0010Ü\u0001\u001a\u00020k2\u0007\u0010Ý\u0001\u001a\u00020\u00052\u0007\u0010Þ\u0001\u001a\u00020kJ\u0010\u0010ß\u0001\u001a\u00020\\2\u0007\u0010à\u0001\u001a\u00020\u0005J\u0007\u0010á\u0001\u001a\u00020\\J\u0012\u0010â\u0001\u001a\u00020\\2\t\u0010ã\u0001\u001a\u0004\u0018\u00010\u0005J\u0011\u0010ä\u0001\u001a\u00020\\2\b\u0010ª\u0001\u001a\u00030«\u0001J\u001b\u0010å\u0001\u001a\u00020\\2\b\u0010æ\u0001\u001a\u00030«\u00012\b\u0010ª\u0001\u001a\u00030«\u0001J\u001b\u0010ç\u0001\u001a\u00020\\2\b\u0010æ\u0001\u001a\u00030«\u00012\b\u0010ª\u0001\u001a\u00030«\u0001J\u0007\u0010è\u0001\u001a\u00020\\J\u0010\u0010é\u0001\u001a\u00020\\2\u0007\u0010ê\u0001\u001a\u00020\u0005J\u0007\u0010ë\u0001\u001a\u00020\\J\u0007\u0010ì\u0001\u001a\u00020\\R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006í\u0001"}, m122960d2 = {"Lcom/expedia/bookings/packages/tracking/PackagesOmnitureTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "TAG", "", "PACKAGES_LOB", "PACKAGES_SEATING_CLASS_SELECT", "CHECKOUT_ERROR_PAGE_NAME", "PACKAGES_DESTINATION_SEARCH", "PACKAGES_DESTINATION_SEARCH_FH_TAB_CLICK", "PACKAGES_DESTINATION_SEARCH_FC_TAB_CLICK", "PACKAGES_DESTINATION_SEARCH_HC_TAB_CLICK", "PACKAGES_DESTINATION_SEARCH_FHC_TAB_CLICK", "PACKAGES_HOTEL_SEARCH_MAP_LOAD", "PACKAGES_HOTEL_SEARCH_RESULT_FILTERS_LOAD", "PACKAGES_HOTEL_SEARCH_RESULT_LOAD", "PACKAGES_HOTEL_SEARCH_SPONSORED_PRESENT", "PACKAGES_HOTEL_SEARCH_SPONSORED_NOT_PRESENT", "PACKAGES_HOTEL_SEARCH_ZERO_RESULT_LOAD", "PACKAGES_HOTEL_MAP_TO_LIST_VIEW", "PACKAGES_HOTEL_MAP_PIN_TAP", "PACKAGES_HOTEL_CAROUSEL_TAP", "PACKAGES_HOTEL_MAP_SEARCH_AREA", "PACKAGES_MID_SERVER_ERROR", "PACKAGES_HOTEL_RT_OUT_RESULTS", "PACKAGES_HOTEL_RT_IN_RESULTS", "PACKAGES_HOTEL_DETAILS_LOAD", "PACKAGES_HOTEL_DETAILS_BOOK_BY_PHONE", "PACKAGES_HOTEL_DETAILS_SELECT_ROOM_TEMPLATE", "PACKAGES_HOTELS_DETAIL_GALLERY_CLICK", "PACKAGES_HOTELS_DETAIL_ROOM_GALLERY_CLICK", "PACKAGES_HOTEL_DETAILS_RESORT_FEE_INFO", "PACKAGES_HOTEL_DETAILS_RENOVATION_INFO", "PACKAGES_BUNDLE_VIEW_OVERVIEW_LOAD_TEMPLATE", "PACKAGES_BUNDLE_VIEW_TAP", "PACKAGES_BUNDLE_UPSELL_TAP_TO_UPGRADE", "PACKAGES_BUNDLE_UPSELL_TAP_TO_CHANGE", "PACKAGES_BUNDLE_UPSELL_WIDGET_VISIBLE", "PACKAGES_BUNDLE_OVERVIEW_LOAD", "PACKAGES_BUNDLE_OVERVIEW_PRODUCT_EXPAND_TEMPLATE", "PACKAGES_BUNDLE_OVERVIEW_SAVINGS_SHOWN", "PACKAGES_BUNDLE_OVERVIEW_SAVINGS_PERCENTAGE_TEMPLATE", "PACKAGES_SEARCH_TRAVELER_PICKER_CLICK_TEMPLATE", "PACKAGES_FLIGHT_BAGGAGE_FEE_CLICK", "PACKAGES_FLIGHT_SORT_FILTER_LOAD", "PACKAGES_FLIGHT_FILTER_STOPS_TEMPLATE", "PACKAGES_FLIGHT_FILTER_AIRLINES_TEMPLATE", "PACKAGES_FLIGHT_FILTER_DURATION", "PACKAGES_HOTEL_DETAILS_BOOK_ROOM", "PACKAGES_HOTEL_DETAILS_VIEW_ROOM", "PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO", "PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO_3PI", "PACKAGES_HOTEL_DETAILS_MAP", "PACKAGES_HOTEL_DETAILS_MAP_SELECT_ROOM", "PACKAGES_HIS_MAP_ADD_POI", "PACKAGES_HIS_MAP_CLEAR_POI", "PACKAGES_HIS_SEARCH_LOCATION_INFOSITE", "PACKAGES_HIS_SEARCH_LOCATION_INFOSITE_MAP", "PACKAGES_HIS_MAP_TAP_POI_PIN", "PACKAGES_MAP_SELECT_POI", "PACKAGES_POI_DETAIL_ERROR", "PACKAGES_SEE_ALL_AMENITIES_CLICK", "PACKAGES_CLEANLINESS_SEE_ALL_CLICK", "PACKAGES_SHOPPING_ERROR", "PACKAGES_CHECKOUT_ERROR", "PACKAGES_CHECKOUT_ERROR_RETRY", "PACKAGES_SEARCH_VALIDATION_ERROR", "PACKAGES_BUNDLE_PRICE_CHANGE", "PACKAGES_CHECKOUT_TRANSITION", "PACKAGES_HOTELS_SEARCH_REFINE", "PACKAGES_HOTELS_FILTER_FREE_CANCELLATION", "PACKAGES_BUNDLE_EDIT", "PACKAGES_DORMANT_REDIRECT", "PACKAGES_BUNDLE_OVERVIEW_COST_BREAKDOWN_LOAD", "PACKAGES_HOTEL_SEARCH_RESULTS_SCROLL", "PACKAGES_START_OVER_DIALOG", "PACKAGES_ROOM_ADD_REMOVE_TEMPLATE", "PACKAGES_CHECKOUT_BUTTON_CLICK_TEMPLATE", "PACKAGES_UPSELL_CLASS_CHANGED", "PACKAGES_HOTEL_SEARCH_SLIM_CARD_TEMPLATE", "PACKAGES_HOTEL_GALLERY_SCROLL", "PACKAGES_HOTEL_SEARCH_OPEN_MAP_PILL", "PACKAGES_HOTEL_SEARCH_OPEN_MAP_SWIPE", "PACKAGES_HOTEL_SEARCH_OPEN_MAP_WIDGET", "PACKAGES_DRIVER_AGE_UN_CHECK", "PACKAGES_RS_ITEMS_TEMPLATE", "PACKAGES_RS_ITEM_CLICK_TEMPLATE", "PACKAGES_FC_RS_ITEM_CLICK_TEMPLATE", "PACKAGES_WEBVIEW_CLOSE", "PACKAGES_WEBVIEW_BACK", "trackPackagesDestinationSearchInit", "", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "trackPackagePageLoadEventStandard", "pageName", "trackPackagesHSRMapInit", "trackPackageFilteredHSRLoad", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/multiitem/BundleSearchResponse;", "trackPackagesHSRLoad", "trackPackagesMapOpenPill", "trackPackagesMapOpenWidget", "trackPackagesMapOpenSwipe", "trackPackagesPartialHotelDatesSelection", "isChecked", "", "trackPackagesHotelMapToList", "trackPackagesHotelMapPinTap", "trackPackagesHotelMapCarouselPropertyClick", "trackPackagesHotelMapSearchThisAreaClick", "trackPackagesHotelMapLinkEvent", "link", "trackPackagesMIDCreateTripError", "errorType", "trackPackagesFlightRoundTripOutLoad", "trackPackagesFlightRoundTripInLoad", "trackPackagesHotelInfoLoad", "hotelOffersResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "isCheapestHotelRoom3PI", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "getPriceDifferenceInfoFor3PI", "getCheapestRoomForMerchantAnd3PI", "Lkotlin/Pair;", "trackPackagesHotelInfoActionBookPhone", "trackPackagesHotelInfoActionSelectRoom", "stickyButton", "trackPackageHotelDetailGalleryClick", "trackPackageHotelDetailRoomGalleryClick", "trackPackagesHotelResortFeeInfo", "trackPackagesHotelRenovationInfo", "trackPackagesViewBundleLoad", "step", "Lcom/expedia/bookings/enums/BundleWidgetStep;", "isFirstBundleLaunch", "trackPackagesBundleWidgetTap", "trackPackagesUpsellWidgetTap", "hasClassUpgraded", "trackPackagesUpsellWidgetVisibility", "trackPackagesBundlePageLoad", "isFareFamilyAvailable", "oldSelectedFareFamily", "newlySelectedFareClass", "trackPackagesBundleProductExpandClick", "cardType", "isExpanding", "trackPackagesSavingsOnRD", "trackPackagesSearchClick", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "trackPackagesSavingsPercentageOnRD", "grade", "trackPackagesSearchTravelerPickerChooser", TextNodeElement.JSON_PROPERTY_TEXT, "trackPackagesFlightBaggageFeeClick", "trackPackagesFlightSortFilterLoad", "trackPackagesFlightFilterAirlines", "selectedAirlineTag", "trackPackagesFlightFilterDuration", "trackPackagesHotelRoomBookClick", "trackPackagesHotelViewBookClick", "trackPackagesHotelRoomInfoClick", "isThreePI", "trackPackagesHotelMapViewClick", "trackPackagesHotelMapSelectRoomClick", "trackPackagesPOIAddedOnHISMap", "count", "", "trackPackagesClearHISMapPOIS", "trackPackagesHISPoiDetailError", "errorReason", "trackPackagesSearchLandMarkClickedOnHIS", "trackPackagesSearchLandMarkClickedOnHISMap", "trackPackagesPOIMarkerClick", "trackPackagesHotelMapSelectPOI", "trackPackagesAllAmenitiesClick", "trackPackagesCleanlinessSeeAllClick", "trackPackagesShoppingError", Logger.ERROR_INFO, "trackPackagesCheckoutError", "trackPackagesCheckoutErrorRetry", "trackPackagesSearchValidationError", "errorTag", "trackPackagesCreateTripPriceChange", "priceDiff", "trackPackagesHotelFilterPageLoad", "trackFreeCancellationLinkClicked", "trackMessagingCardOnPHSR", "trackPackagesBundleEditClick", "trackPackagesBundleEditItemClick", "itemType", "trackPackagesDormantUserHomeRedirect", "trackPackagesPageLoadWithDPageName", "trackPackagesCommonDetails", "Lcom/expedia/analytics/legacy/AppAnalytics;", "trackPackagesBundleOverviewCostBreakdownLoad", "trackPackagesBundleOverviewStartOverDialogShown", "trackPackagesBundleOverviewStartOverDialogAction", "action", "trackCheckoutButtonClick", "status", "trackPackagesScrollDepth", "scrollDepth", "trackPackagesGuideScreenShown", "counter", "trackPackagesGuideScreenClosed", "trackPackagesRouteHappyEmptyResults", "isOutboundFlight", "trackPackagesRouteHappyResultsCountRatio", "routeHappyCount", "totalCount", "trackRouteHappyNotApplicable", "trackRoomAddOrRemove", "isAdded", "trackCheckoutWebViewLoaded", "trackFlightTimeFilter", "isDepartureTimeFilter", "filterRange", "isFilterSelected", "trackGenericSlimCardOnpHSR", "type", "trackDriverAgeCheckboxUnChecked", "trackImageLoadLatency", "downloadTimeInSec", "trackRecentSearchDisplayed", "trackRecentSearchItemClicked", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "trackFCRecentSearchItemClicked", "trackFlightCabinClassViewDisplayed", "trackFlightCabinClassSelect", "cabinClass", "trackAppCarWebViewClose", "trackAppCarWebViewBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagesOmnitureTracking extends OmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String PACKAGES_SEATING_CLASS_SELECT = "App.Package.DS.SeatingClass";

    @NotNull
    public static final PackagesOmnitureTracking INSTANCE = new PackagesOmnitureTracking();

    @NotNull
    private static final String TAG = "PackagesOmnitureTracking";

    @NotNull
    private static final String PACKAGES_LOB = "package:FH";

    @NotNull
    private static final String CHECKOUT_ERROR_PAGE_NAME = "App.Checkout.Error";

    @NotNull
    private static final String PACKAGES_DESTINATION_SEARCH = "App.Package.Dest-Search";

    @NotNull
    private static final String PACKAGES_DESTINATION_SEARCH_FH_TAB_CLICK = "App.Package.DS.Search.FH.Clicked";

    @NotNull
    private static final String PACKAGES_DESTINATION_SEARCH_FC_TAB_CLICK = "App.Package.DS.Search.FC.Clicked";

    @NotNull
    private static final String PACKAGES_DESTINATION_SEARCH_HC_TAB_CLICK = "App.Package.DS.Search.HC.Clicked";

    @NotNull
    private static final String PACKAGES_DESTINATION_SEARCH_FHC_TAB_CLICK = "App.Package.DS.Search.FHC.Clicked";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_MAP_LOAD = "App.Package.Hotels.Search.Map";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_RESULT_FILTERS_LOAD = "App.Package.Hotels.Search.Filtered";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_RESULT_LOAD = "App.Package.Hotels.Search";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_SPONSORED_PRESENT = "App.Package.Hotels.Search.Sponsored.YES";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_SPONSORED_NOT_PRESENT = "App.Package.Hotels.Search.Sponsored.NO";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_ZERO_RESULT_LOAD = "App.Package.Hotels-Search.NoResults";

    @NotNull
    private static final String PACKAGES_HOTEL_MAP_TO_LIST_VIEW = "App.Package.Hotels.Search.Expand.List";

    @NotNull
    private static final String PACKAGES_HOTEL_MAP_PIN_TAP = "App.Package.Hotels.Search.TapPin";

    @NotNull
    private static final String PACKAGES_HOTEL_CAROUSEL_TAP = "App.Package.Hotels.Search.Expand.Package";

    @NotNull
    private static final String PACKAGES_HOTEL_MAP_SEARCH_AREA = "App.Package.Hotels.Search.AreaSearch";

    @NotNull
    private static final String PACKAGES_MID_SERVER_ERROR = "App.Package.Checkout.Error";

    @NotNull
    private static final String PACKAGES_HOTEL_RT_OUT_RESULTS = "App.Package.Flight.Search.Roundtrip.Out";

    @NotNull
    private static final String PACKAGES_HOTEL_RT_IN_RESULTS = "App.Package.Flight.Search.Roundtrip.In";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_LOAD = "App.Package.Hotels.Infosite";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_BOOK_BY_PHONE = "App.Package.Infosite.BookPhone";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_SELECT_ROOM_TEMPLATE = "App.Package.Infosite.SelectRoom.";

    @NotNull
    private static final String PACKAGES_HOTELS_DETAIL_GALLERY_CLICK = "App.Package.Hotels.IS.Gallery.Hotel";

    @NotNull
    private static final String PACKAGES_HOTELS_DETAIL_ROOM_GALLERY_CLICK = "App.Package.Hotels.IS.Gallery.Room";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_RESORT_FEE_INFO = "App.Package.ResortFeeInfo";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_RENOVATION_INFO = "App.Package.RenovationInfo";

    @NotNull
    private static final String PACKAGES_BUNDLE_VIEW_OVERVIEW_LOAD_TEMPLATE = "App.Package.BundleView.";

    @NotNull
    private static final String PACKAGES_BUNDLE_VIEW_TAP = "App.Package.BundleWidget.Tap";

    @NotNull
    private static final String PACKAGES_BUNDLE_UPSELL_TAP_TO_UPGRADE = "App.Package.RD.FareFamily.SelectUpgrade";

    @NotNull
    private static final String PACKAGES_BUNDLE_UPSELL_TAP_TO_CHANGE = "App.Package.RD.FareFamily.ChangeClass";

    @NotNull
    private static final String PACKAGES_BUNDLE_UPSELL_WIDGET_VISIBLE = "App.Package.RD.FareFamily.Impression";

    @NotNull
    private static final String PACKAGES_BUNDLE_OVERVIEW_LOAD = "App.Package.RateDetails";

    @NotNull
    private static final String PACKAGES_BUNDLE_OVERVIEW_PRODUCT_EXPAND_TEMPLATE = "App.Package.RD.Details.";

    @NotNull
    private static final String PACKAGES_BUNDLE_OVERVIEW_SAVINGS_SHOWN = "App.Package.RD.SavingsAvailable";

    @NotNull
    private static final String PACKAGES_BUNDLE_OVERVIEW_SAVINGS_PERCENTAGE_TEMPLATE = "App.Package.RD.PS=";

    @NotNull
    private static final String PACKAGES_SEARCH_TRAVELER_PICKER_CLICK_TEMPLATE = "App.Package.Traveler.";

    @NotNull
    private static final String PACKAGES_FLIGHT_BAGGAGE_FEE_CLICK = "App.Package.Flight.Search.BaggageFee";

    @NotNull
    private static final String PACKAGES_FLIGHT_SORT_FILTER_LOAD = "App.Package.Flight.Search.Filter";

    @NotNull
    private static final String PACKAGES_FLIGHT_FILTER_STOPS_TEMPLATE = "App.Package.Flight.Search.Filter.";

    @NotNull
    private static final String PACKAGES_FLIGHT_FILTER_AIRLINES_TEMPLATE = "App.Package.Flight.Search.Filter.Airline.";

    @NotNull
    private static final String PACKAGES_FLIGHT_FILTER_DURATION = "App.Package.Flight.Search.Filter.Duration";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_BOOK_ROOM = "App.Package.Hotels.IS.BookRoom";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_VIEW_ROOM = "App.Package.Hotels.IS.ViewRoom";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO = "App.Package.Hotels.Infosite.ShowRoomInfo";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO_3PI = "App.Package.Hotels.Infosite.ShowRoomInfo.3PI";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_MAP = "App.Package.Infosite.Map";

    @NotNull
    private static final String PACKAGES_HOTEL_DETAILS_MAP_SELECT_ROOM = "App.Package.IS.Map.SelectRoom";

    @NotNull
    private static final String PACKAGES_HIS_MAP_ADD_POI = "App.Package.IS.Map.AddPOI.";

    @NotNull
    private static final String PACKAGES_HIS_MAP_CLEAR_POI = "App.Package.IS.Map.ClearPOI";

    @NotNull
    private static final String PACKAGES_HIS_SEARCH_LOCATION_INFOSITE = "App.Package.Infosite.FindPOI";

    @NotNull
    private static final String PACKAGES_HIS_SEARCH_LOCATION_INFOSITE_MAP = "App.Package.IS.Map.FindPOI";

    @NotNull
    private static final String PACKAGES_HIS_MAP_TAP_POI_PIN = "App.Package.IS.Map.TapPin.POI";

    @NotNull
    private static final String PACKAGES_MAP_SELECT_POI = "App.Package.IS.Map.TapPin.POI";

    @NotNull
    private static final String PACKAGES_POI_DETAIL_ERROR = "App.Package.IS.Map.POI.Detail.Error";

    @NotNull
    private static final String PACKAGES_SEE_ALL_AMENITIES_CLICK = "App.Package.IS.AllAmenities";

    @NotNull
    private static final String PACKAGES_CLEANLINESS_SEE_ALL_CLICK = "App.Package.IS.CleanlinessInfo";

    @NotNull
    private static final String PACKAGES_SHOPPING_ERROR = "App.Package.Shopping.Error";

    @NotNull
    private static final String PACKAGES_CHECKOUT_ERROR = "App.Package.Checkout.Error";

    @NotNull
    private static final String PACKAGES_CHECKOUT_ERROR_RETRY = "App.Package.CKO.Error.Retry";

    @NotNull
    private static final String PACKAGES_SEARCH_VALIDATION_ERROR = "App.Package.Search.Validation.Error";

    @NotNull
    private static final String PACKAGES_BUNDLE_PRICE_CHANGE = "App.Package.RD.PriceChange";

    @NotNull
    private static final String PACKAGES_CHECKOUT_TRANSITION = "App.Package.CKOTransition";

    @NotNull
    private static final String PACKAGES_HOTELS_SEARCH_REFINE = "App.Package.Hotels.Search.Filter";

    @NotNull
    private static final String PACKAGES_HOTELS_FILTER_FREE_CANCELLATION = "App.Package.Hotels.Search.Filter.FreeCancel";

    @NotNull
    private static final String PACKAGES_BUNDLE_EDIT = "App.Package.RD.Edit";

    @NotNull
    private static final String PACKAGES_DORMANT_REDIRECT = "APP.PACKAGE.DORMANT.HOMEREDIRECT";

    @NotNull
    private static final String PACKAGES_BUNDLE_OVERVIEW_COST_BREAKDOWN_LOAD = "App.Package.RD.PriceSummary";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_RESULTS_SCROLL = "App.Package.Hotels.Search.Scroll.";

    @NotNull
    private static final String PACKAGES_START_OVER_DIALOG = "App.Package.RD.StartOver";

    @NotNull
    private static final String PACKAGES_ROOM_ADD_REMOVE_TEMPLATE = "App.Package.Room.";

    @NotNull
    private static final String PACKAGES_CHECKOUT_BUTTON_CLICK_TEMPLATE = "App.Package.RD.CKO.CT.";

    @NotNull
    private static final String PACKAGES_UPSELL_CLASS_CHANGED = "App.Package.RD.FareFamily.ClassChanged.{original_class}|{new_class}";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_SLIM_CARD_TEMPLATE = "App.Package.Hotels.Search.SlimCard.";

    @NotNull
    private static final String PACKAGES_HOTEL_GALLERY_SCROLL = "App.Package.Hotels.IS.Gallery.Hotel.Scroll";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_OPEN_MAP_PILL = "App.Package.Hotels.Search.OpenMap.Pill";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_OPEN_MAP_SWIPE = "App.Package.Hotels.Search.OpenMap.Swipe";

    @NotNull
    private static final String PACKAGES_HOTEL_SEARCH_OPEN_MAP_WIDGET = "App.Package.Hotels.Search.OpenMap.Widget";

    @NotNull
    private static final String PACKAGES_DRIVER_AGE_UN_CHECK = "App.Package.FC.Ageuncheck";

    @NotNull
    private static final String PACKAGES_RS_ITEMS_TEMPLATE = "App.Package.Dest.Search.RS.";

    @NotNull
    private static final String PACKAGES_RS_ITEM_CLICK_TEMPLATE = "App.Package.Dest.Search.RS.Clicked.";

    @NotNull
    private static final String PACKAGES_FC_RS_ITEM_CLICK_TEMPLATE = "App.Package.FC.Dest.Search.RS.Clicked.";

    @NotNull
    private static final String PACKAGES_WEBVIEW_CLOSE = "App.Package.FH.Package-Search.WebView.Close";

    @NotNull
    private static final String PACKAGES_WEBVIEW_BACK = "App.Package.FH.Package-Search.WebView.Back";

    private PackagesOmnitureTracking() {
    }

    private final Pair<HotelOffersResponse.HotelRoomResponse, HotelOffersResponse.HotelRoomResponse> getCheapestRoomForMerchantAnd3PI(List<? extends HotelOffersResponse.HotelRoomResponse> rooms) {
        Object next;
        List<? extends HotelOffersResponse.HotelRoomResponse> list = rooms;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((HotelOffersResponse.HotelRoomResponse) obj).isThreePI) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                BigDecimal bigDecimal = ((HotelOffersResponse.HotelRoomResponse) next).packageHotelDeltaPrice.amount;
                do {
                    Object next3 = it.next();
                    BigDecimal bigDecimal2 = ((HotelOffersResponse.HotelRoomResponse) next3).packageHotelDeltaPrice.amount;
                    if (bigDecimal.compareTo(bigDecimal2) > 0) {
                        next = next3;
                        bigDecimal = bigDecimal2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) next;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!((HotelOffersResponse.HotelRoomResponse) obj2).isThreePI) {
                arrayList2.add(obj2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next2 = it4.next();
            if (it4.hasNext()) {
                BigDecimal bigDecimal3 = ((HotelOffersResponse.HotelRoomResponse) next2).packageHotelDeltaPrice.amount;
                do {
                    Object next4 = it4.next();
                    BigDecimal bigDecimal4 = ((HotelOffersResponse.HotelRoomResponse) next4).packageHotelDeltaPrice.amount;
                    if (bigDecimal3.compareTo(bigDecimal4) > 0) {
                        next2 = next4;
                        bigDecimal3 = bigDecimal4;
                    }
                } while (it4.hasNext());
            }
        }
        return new Pair<>((HotelOffersResponse.HotelRoomResponse) next2, hotelRoomResponse);
    }

    private final String getPriceDifferenceInfoFor3PI(List<? extends HotelOffersResponse.HotelRoomResponse> rooms) {
        String string;
        String string2;
        String str;
        String string3;
        String string4;
        HotelOffersResponse.RateInfo rateInfo;
        HotelRate hotelRate;
        Money money;
        BigDecimal bigDecimal;
        HotelOffersResponse.RateInfo rateInfo2;
        HotelRate hotelRate2;
        Money money2;
        BigDecimal bigDecimal2;
        Pair<HotelOffersResponse.HotelRoomResponse, HotelOffersResponse.HotelRoomResponse> cheapestRoomForMerchantAnd3PI = getCheapestRoomForMerchantAnd3PI(rooms);
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM122967a = cheapestRoomForMerchantAnd3PI.m122967a();
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM122968b = cheapestRoomForMerchantAnd3PI.m122968b();
        String str2 = "NA";
        if (hotelRoomResponseM122968b == null || (rateInfo2 = hotelRoomResponseM122968b.rateInfo) == null || (hotelRate2 = rateInfo2.chargeableRateInfo) == null || (money2 = hotelRate2.packageBasePrice) == null || (bigDecimal2 = money2.amount) == null || (string = bigDecimal2.toString()) == null) {
            string = "NA";
        }
        if (hotelRoomResponseM122967a == null || (rateInfo = hotelRoomResponseM122967a.rateInfo) == null || (hotelRate = rateInfo.chargeableRateInfo) == null || (money = hotelRate.packageBasePrice) == null || (bigDecimal = money.amount) == null || (string2 = bigDecimal.toString()) == null) {
            string2 = "NA";
        }
        if (hotelRoomResponseM122968b == null || hotelRoomResponseM122967a == null) {
            str = "NA";
            string3 = str;
            string4 = string3;
        } else {
            BigDecimal amount = hotelRoomResponseM122967a.rateInfo.chargeableRateInfo.packageTotalPrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount, "amount");
            BigDecimal amount2 = hotelRoomResponseM122968b.rateInfo.chargeableRateInfo.packageTotalPrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount2, "amount");
            BigDecimal bigDecimalSubtract = amount.subtract(amount2);
            Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
            String string5 = bigDecimalSubtract.toString();
            BigDecimal amount3 = hotelRoomResponseM122967a.rateInfo.chargeableRateInfo.packageTotalPrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount3, "amount");
            RoundingMode roundingMode = RoundingMode.HALF_EVEN;
            BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(amount3, roundingMode);
            Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
            BigDecimal bigDecimalMultiply = bigDecimalDivide.multiply(new BigDecimal(100));
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
            String string6 = bigDecimalMultiply.toString();
            BigDecimal amount4 = hotelRoomResponseM122967a.rateInfo.chargeableRateInfo.packageBasePrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount4, "amount");
            BigDecimal amount5 = hotelRoomResponseM122968b.rateInfo.chargeableRateInfo.packageBasePrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount5, "amount");
            BigDecimal bigDecimalSubtract2 = amount4.subtract(amount5);
            Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract2, "subtract(...)");
            string4 = bigDecimalSubtract2.toString();
            BigDecimal amount6 = hotelRoomResponseM122967a.rateInfo.chargeableRateInfo.packageBasePrice.amount;
            Intrinsics.checkNotNullExpressionValue(amount6, "amount");
            BigDecimal bigDecimalDivide2 = bigDecimalSubtract2.divide(amount6, roundingMode);
            Intrinsics.checkNotNullExpressionValue(bigDecimalDivide2, "divide(...)");
            BigDecimal bigDecimalMultiply2 = bigDecimalDivide2.multiply(new BigDecimal(100));
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply2, "multiply(...)");
            string3 = bigDecimalMultiply2.toString();
            str = string6;
            str2 = string5;
        }
        return "3PI:" + string + "|ESR:" + string2 + "|PDT:" + str2 + "|PDTP:" + str + "|PD:" + string4 + "|PDP:" + string3;
    }

    private final boolean isCheapestHotelRoom3PI(List<? extends HotelOffersResponse.HotelRoomResponse> rooms) {
        Object obj;
        Iterator<T> it = rooms.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                BigDecimal bigDecimal = ((HotelOffersResponse.HotelRoomResponse) next).packageHotelDeltaPrice.amount;
                do {
                    Object next2 = it.next();
                    BigDecimal bigDecimal2 = ((HotelOffersResponse.HotelRoomResponse) next2).packageHotelDeltaPrice.amount;
                    if (bigDecimal.compareTo(bigDecimal2) > 0) {
                        next = next2;
                        bigDecimal = bigDecimal2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) obj;
        if (hotelRoomResponse != null) {
            return hotelRoomResponse.isThreePI;
        }
        return false;
    }

    private final void trackPackagePageLoadEventStandard(String pageName, PageUsableData pageUsableData) {
        Log.m40552d(TAG, "Tracking \"" + pageName + "\" pageLoad");
        OmnitureTracking.createTrackPageLoadEventBase(pageName, pageUsableData, PACKAGES_LOB).track();
    }

    public static /* synthetic */ void trackPackagesBundlePageLoad$default(PackagesOmnitureTracking packagesOmnitureTracking, PageUsableData pageUsableData, boolean z14, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        packagesOmnitureTracking.trackPackagesBundlePageLoad(pageUsableData, z14, str, str2);
    }

    private final AppAnalytics trackPackagesCommonDetails(String pageName, PageUsableData pageUsableData) {
        Log.m40552d(TAG, "Tracking \"" + pageName + "\" pageLoad");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(pageName, null, PACKAGES_LOB);
        if (pageUsableData != null) {
            OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsCreateTrackPageLoadEventBase, pageUsableData);
        }
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        return appAnalyticsCreateTrackPageLoadEventBase;
    }

    public static /* synthetic */ AppAnalytics trackPackagesCommonDetails$default(PackagesOmnitureTracking packagesOmnitureTracking, String str, PageUsableData pageUsableData, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            pageUsableData = null;
        }
        return packagesOmnitureTracking.trackPackagesCommonDetails(str, pageUsableData);
    }

    private final void trackPackagesHotelMapLinkEvent(String link) {
        OmnitureTracking.createAndTrackLinkEvent(link, "Search Results Map View");
    }

    private final void trackPackagesPageLoadWithDPageName(String pageName, PageUsableData pageUsableData) {
        trackPackagesCommonDetails(pageName, pageUsableData).track();
    }

    public static /* synthetic */ void trackPackagesViewBundleLoad$default(PackagesOmnitureTracking packagesOmnitureTracking, BundleWidgetStep bundleWidgetStep, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        packagesOmnitureTracking.trackPackagesViewBundleLoad(bundleWidgetStep, z14);
    }

    public final void trackAppCarWebViewBack() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_WEBVIEW_BACK, "Package Webview");
    }

    public final void trackAppCarWebViewClose() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_WEBVIEW_CLOSE, "Package Webview");
    }

    public final void trackCheckoutButtonClick(@NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_CHECKOUT_BUTTON_CLICK_TEMPLATE + status, "Rate Details");
    }

    public final void trackCheckoutWebViewLoaded() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_CHECKOUT_TRANSITION, "Package Checkout");
    }

    public final void trackDriverAgeCheckboxUnChecked() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_DRIVER_AGE_UN_CHECK, "Search button clicked");
    }

    public final void trackFCRecentSearchItemClicked(int index, int count) {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_FC_RS_ITEM_CLICK_TEMPLATE + index + TypeaheadConstants.DOT_VALUE + count, "Package F+C Recent Search item Clicked");
    }

    public final void trackFlightCabinClassSelect(@NotNull String cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Package.DS.SeatingClass." + cabinClass), "Fare Family", null, false, null, 14, null);
    }

    public final void trackFlightCabinClassViewDisplayed() {
        Log.m40552d(TAG, "Tracking \"" + PACKAGES_SEATING_CLASS_SELECT + "\" page load...");
        trackPackagePageLoadEventStandard(PACKAGES_SEATING_CLASS_SELECT, null);
    }

    public final void trackFlightTimeFilter(boolean isDepartureTimeFilter, @NotNull String filterRange, boolean isFilterSelected) {
        Intrinsics.checkNotNullParameter(filterRange, "filterRange");
        String str = isDepartureTimeFilter ? "Departure" : "Arrival";
        String str2 = isFilterSelected ? "Add" : "Remove";
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_FLIGHT_FILTER_STOPS_TEMPLATE + str + TypeaheadConstants.DOT_VALUE + filterRange + TypeaheadConstants.DOT_VALUE + str2, "Search Results Filter");
    }

    public final void trackFreeCancellationLinkClicked() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTELS_FILTER_FREE_CANCELLATION, "Search Results Sort");
    }

    public final void trackGenericSlimCardOnpHSR(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String str = PACKAGES_HOTEL_SEARCH_SLIM_CARD_TEMPLATE;
        Log.m40552d("OmnitureTracking", "Tracking \"" + str + "\" display...");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(type);
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(sb4.toString()), "Package Hotel Search Results", null, false, null, 14, null);
    }

    public final void trackImageLoadLatency(String downloadTimeInSec) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(PACKAGES_HOTEL_GALLERY_SCROLL);
        appAnalyticsCreateTrackLinkEvent.appendEvents("event220,event221=" + downloadTimeInSec);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Gallery Scroll", null, false, null, 14, null);
    }

    public final void trackMessagingCardOnPHSR() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_SEARCH_SLIM_CARD_TEMPLATE + "GTT.TAP", "Search Results Sort");
    }

    public final void trackPackageFilteredHSRLoad(@NotNull BundleSearchResponse response, @NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        if (response.getHotelResultsCount() > 0) {
            String str = TAG;
            String str2 = PACKAGES_HOTEL_SEARCH_RESULT_FILTERS_LOAD;
            Log.m40552d(str, "Tracking \"" + str2 + "\"");
            AppAnalytics appAnalyticsTrackPackagesCommonDetails = trackPackagesCommonDetails(str2, pageUsableData);
            appAnalyticsTrackPackagesCommonDetails.setProp(1, String.valueOf(response.getHotelResultsCount()));
            appAnalyticsTrackPackagesCommonDetails.track();
        }
    }

    public final void trackPackageHotelDetailGalleryClick() {
        String str = TAG;
        String str2 = PACKAGES_HOTELS_DETAIL_GALLERY_CLICK;
        Log.m40552d(str, "Tracking \"" + str2 + "\" click...");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(str2), "Gallery View", null, false, null, 14, null);
    }

    public final void trackPackageHotelDetailRoomGalleryClick() {
        String str = TAG;
        String str2 = PACKAGES_HOTELS_DETAIL_ROOM_GALLERY_CLICK;
        Log.m40552d(str, "Tracking \"" + str2 + "\" click...");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(str2), "Gallery View", null, false, null, 14, null);
    }

    public final void trackPackagesAllAmenitiesClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_SEE_ALL_AMENITIES_CLICK, Constants.HOTEL_INFO_SITE);
    }

    public final void trackPackagesBundleEditClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_EDIT, "Rate Details");
    }

    public final void trackPackagesBundleEditItemClick(@NotNull String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_EDIT + TypeaheadConstants.DOT_VALUE + itemType, "Rate Details");
    }

    public final void trackPackagesBundleOverviewCostBreakdownLoad() {
        trackPackagesPageLoadWithDPageName(PACKAGES_BUNDLE_OVERVIEW_COST_BREAKDOWN_LOAD, null);
    }

    public final void trackPackagesBundleOverviewStartOverDialogAction(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_START_OVER_DIALOG + TypeaheadConstants.DOT_VALUE + action, "Rate Details");
    }

    public final void trackPackagesBundleOverviewStartOverDialogShown() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_START_OVER_DIALOG, "Rate Details");
    }

    public final void trackPackagesBundlePageLoad(@NotNull PageUsableData pageUsableData, boolean isFareFamilyAvailable, String oldSelectedFareFamily, String newlySelectedFareClass) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        String str = TAG;
        String str2 = PACKAGES_BUNDLE_OVERVIEW_LOAD;
        Log.m40552d(str, "Tracking \"" + str2 + "\"");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, str2, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event4");
        if (isFareFamilyAvailable) {
            if (oldSelectedFareFamily == null || newlySelectedFareClass == null) {
                appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event274");
            } else {
                appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event275");
                String string = C37921a.m113653e(PACKAGES_UPSELL_CLASS_CHANGED).m113662l("original_class", oldSelectedFareFamily).m113662l("new_class", newlySelectedFareClass).m113657b().toString();
                appAnalyticsTrackPackagesCommonDetails$default.setEvar(28, string);
                appAnalyticsTrackPackagesCommonDetails$default.setProp(16, string);
            }
        }
        OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsTrackPackagesCommonDetails$default, pageUsableData);
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesBundleProductExpandClick(@NotNull String cardType, boolean isExpanding) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        StringBuilder sb4 = new StringBuilder(PACKAGES_BUNDLE_OVERVIEW_PRODUCT_EXPAND_TEMPLATE);
        sb4.append(cardType);
        sb4.append(isExpanding ? ".Expand" : ".Collapse");
        OmnitureTracking.createAndTrackLinkEvent(sb4.toString(), "Rate Details");
    }

    public final void trackPackagesBundleWidgetTap() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_VIEW_TAP, "Bundle Widget Tap");
    }

    public final void trackPackagesCheckoutError(@NotNull String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        String str = TAG;
        String str2 = PACKAGES_CHECKOUT_ERROR;
        Log.m40552d(str, "Tracking \"" + str2 + "\" pageLoad...");
        AppAnalytics appAnalyticsCreateTrackCheckoutErrorPageLoadEventBase = OmnitureTracking.createTrackCheckoutErrorPageLoadEventBase(CHECKOUT_ERROR_PAGE_NAME, str2);
        appAnalyticsCreateTrackCheckoutErrorPageLoadEventBase.setProp(36, errorType);
        appAnalyticsCreateTrackCheckoutErrorPageLoadEventBase.track();
    }

    public final void trackPackagesCheckoutErrorRetry() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_CHECKOUT_ERROR_RETRY, "Package Checkout");
    }

    public final void trackPackagesCleanlinessSeeAllClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_CLEANLINESS_SEE_ALL_CLICK, Constants.HOTEL_INFO_SITE);
    }

    public final void trackPackagesClearHISMapPOIS() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HIS_MAP_CLEAR_POI, "Infosite Map");
    }

    public final void trackPackagesCreateTripPriceChange(int priceDiff) {
        OmnitureTracking.trackPriceChange(OmnitureTracking.getFreshTrackingObject(), priceDiff, PACKAGES_BUNDLE_PRICE_CHANGE, "PKG|", "Rate Details View");
    }

    public final void trackPackagesDestinationSearchInit(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        trackPackagePageLoadEventStandard(PACKAGES_DESTINATION_SEARCH, pageUsableData);
    }

    public final void trackPackagesDormantUserHomeRedirect() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_DORMANT_REDIRECT, "Dormant Redirect");
    }

    public final void trackPackagesFlightBaggageFeeClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_FLIGHT_BAGGAGE_FEE_CLICK, "Flight Baggage Fee");
    }

    public final void trackPackagesFlightFilterAirlines(@NotNull String selectedAirlineTag) {
        Intrinsics.checkNotNullParameter(selectedAirlineTag, "selectedAirlineTag");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_FLIGHT_FILTER_AIRLINES_TEMPLATE + selectedAirlineTag, "Search Results Filter");
    }

    public final void trackPackagesFlightFilterDuration() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_FLIGHT_FILTER_DURATION, "Search Results Filter");
    }

    public final void trackPackagesFlightRoundTripInLoad(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTEL_RT_IN_RESULTS, pageUsableData);
    }

    public final void trackPackagesFlightRoundTripOutLoad(@NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTEL_RT_OUT_RESULTS, pageUsableData);
    }

    public final void trackPackagesFlightSortFilterLoad() {
        trackPackagesPageLoadWithDPageName(PACKAGES_FLIGHT_SORT_FILTER_LOAD, null);
    }

    public final void trackPackagesGuideScreenClosed(int counter) {
        String str = PACKAGES_HOTEL_RT_OUT_RESULTS + ".AmenitiesPopup.Ok." + counter;
        OmnitureTracking.createAndTrackLinkEvent(str, str);
    }

    public final void trackPackagesGuideScreenShown(int counter) {
        String str = PACKAGES_HOTEL_RT_OUT_RESULTS + ".AmenitiesPopupshown." + counter;
        OmnitureTracking.createAndTrackLinkEvent(str, str);
    }

    public final void trackPackagesHISPoiDetailError(@NotNull String errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        String str = PACKAGES_POI_DETAIL_ERROR;
        Log.m40552d("OmnitureTracking", "Tracking \"" + str + "\" pageLoad...");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, str, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.setProp(36, errorReason);
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesHSRLoad(@NotNull BundleSearchResponse response, @NotNull PageUsableData pageUsableData) {
        AppAnalytics appAnalyticsTrackPackagesCommonDetails;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        if (response.getHotelResultsCount() > 0) {
            String str = TAG;
            String str2 = PACKAGES_HOTEL_SEARCH_RESULT_LOAD;
            Log.m40552d(str, "Tracking \"" + str2 + "\"");
            appAnalyticsTrackPackagesCommonDetails = trackPackagesCommonDetails(str2, pageUsableData);
            appAnalyticsTrackPackagesCommonDetails.appendEvents("event12,event53");
            appAnalyticsTrackPackagesCommonDetails.setProp(1, String.valueOf(response.getHotelResultsCount()));
            appAnalyticsTrackPackagesCommonDetails.setProp(46, Package3PIAndMultiSourceUtil.INSTANCE.getNumberOfHotelOffersForEachTSPID(response.getHotelOffersInventoryTypes()));
            if (response.hasSponsoredHotelListing()) {
                String str3 = PACKAGES_HOTEL_SEARCH_SPONSORED_PRESENT;
                appAnalyticsTrackPackagesCommonDetails.setEvar(28, str3);
                appAnalyticsTrackPackagesCommonDetails.setProp(16, str3);
            } else {
                String str4 = PACKAGES_HOTEL_SEARCH_SPONSORED_NOT_PRESENT;
                appAnalyticsTrackPackagesCommonDetails.setEvar(28, str4);
                appAnalyticsTrackPackagesCommonDetails.setProp(16, str4);
            }
            OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsTrackPackagesCommonDetails, pageUsableData);
            if (response.hasAtleastOne3PIOffer()) {
                appAnalyticsTrackPackagesCommonDetails.appendEvents("event161");
            }
            if (response.hasAtleastOneSoldoutHotel()) {
                appAnalyticsTrackPackagesCommonDetails.appendEvents("event14");
            }
        } else {
            String str5 = TAG;
            String str6 = PACKAGES_HOTEL_SEARCH_ZERO_RESULT_LOAD;
            Log.m40552d(str5, "Tracking \"" + str6 + "\"");
            appAnalyticsTrackPackagesCommonDetails = trackPackagesCommonDetails(str6, pageUsableData);
            appAnalyticsTrackPackagesCommonDetails.setProp(36, response.getFirstError().toString());
        }
        appAnalyticsTrackPackagesCommonDetails.track();
    }

    public final void trackPackagesHSRMapInit() {
        trackPackagePageLoadEventStandard(PACKAGES_HOTEL_SEARCH_MAP_LOAD, null);
    }

    public final void trackPackagesHotelFilterPageLoad() {
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTELS_SEARCH_REFINE, null);
    }

    public final void trackPackagesHotelInfoActionBookPhone() {
        String str = TAG;
        String str2 = PACKAGES_HOTEL_DETAILS_BOOK_BY_PHONE;
        Log.m40552d(str, "Tracking \"" + str2 + "\" click...");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(str2);
        appAnalyticsCreateTrackLinkEvent.appendEvents("event34");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Package Infosite", null, false, null, 14, null);
    }

    public final void trackPackagesHotelInfoActionSelectRoom(boolean stickyButton) {
        StringBuilder sb4 = new StringBuilder(PACKAGES_HOTEL_DETAILS_SELECT_ROOM_TEMPLATE);
        if (stickyButton) {
            sb4.append("Sticky");
        } else {
            sb4.append("Top");
        }
        OmnitureTracking.createAndTrackLinkEvent(sb4.toString(), "Package Infosite");
    }

    public final void trackPackagesHotelInfoLoad(@NotNull HotelOffersResponse hotelOffersResponse, @NotNull PageUsableData pageUsableData) {
        Intrinsics.checkNotNullParameter(hotelOffersResponse, "hotelOffersResponse");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, PACKAGES_HOTEL_DETAILS_LOAD, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event3");
        List<HotelOffersResponse.HotelRoomResponse> list = hotelOffersResponse.hotelRoomResponse;
        Intrinsics.m123812g(list);
        List<HotelOffersResponse.HotelRoomResponse> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((HotelOffersResponse.HotelRoomResponse) it.next()).isThreePI) {
                    appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event161");
                    if (isCheapestHotelRoom3PI(list)) {
                        appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event162");
                    }
                }
            }
        }
        if (list.isEmpty()) {
            appAnalyticsTrackPackagesCommonDetails$default.appendEvents("event14");
        }
        appAnalyticsTrackPackagesCommonDetails$default.setProp(19, getPriceDifferenceInfoFor3PI(list));
        Package3PIAndMultiSourceUtil.Companion companion = Package3PIAndMultiSourceUtil.INSTANCE;
        List<HotelOffersResponse.HotelRoomResponse> list3 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
        Iterator<T> it4 = list3.iterator();
        while (it4.hasNext()) {
            arrayList.add(((HotelOffersResponse.HotelRoomResponse) it4.next()).supplierType);
        }
        appAnalyticsTrackPackagesCommonDetails$default.setProp(46, companion.getNumberOfHotelOffersForEachTSPID(arrayList));
        OmnitureTracking.addPageLoadTimeTrackingEvents(appAnalyticsTrackPackagesCommonDetails$default, pageUsableData);
        appAnalyticsTrackPackagesCommonDetails$default.setProducts(";Hotel:" + hotelOffersResponse.hotelId + ";;");
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesHotelMapCarouselPropertyClick() {
        trackPackagesHotelMapLinkEvent(PACKAGES_HOTEL_CAROUSEL_TAP);
    }

    public final void trackPackagesHotelMapPinTap() {
        trackPackagesHotelMapLinkEvent(PACKAGES_HOTEL_MAP_PIN_TAP);
    }

    public final void trackPackagesHotelMapSearchThisAreaClick() {
        trackPackagesHotelMapLinkEvent(PACKAGES_HOTEL_MAP_SEARCH_AREA);
    }

    public final void trackPackagesHotelMapSelectPOI() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_MAP_SELECT_POI, "Infosite Map");
    }

    public final void trackPackagesHotelMapSelectRoomClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_DETAILS_MAP_SELECT_ROOM, "Infosite Map");
    }

    public final void trackPackagesHotelMapToList() {
        trackPackagesHotelMapLinkEvent(PACKAGES_HOTEL_MAP_TO_LIST_VIEW);
    }

    public final void trackPackagesHotelMapViewClick() {
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTEL_DETAILS_MAP, null);
    }

    public final void trackPackagesHotelRenovationInfo() {
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTEL_DETAILS_RENOVATION_INFO, null);
    }

    public final void trackPackagesHotelResortFeeInfo() {
        trackPackagesPageLoadWithDPageName(PACKAGES_HOTEL_DETAILS_RESORT_FEE_INFO, null);
    }

    public final void trackPackagesHotelRoomBookClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_DETAILS_BOOK_ROOM, "Room Info");
    }

    public final void trackPackagesHotelRoomInfoClick(boolean isThreePI) {
        if (isThreePI) {
            OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO_3PI, "Room Info");
        } else {
            OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_DETAILS_SHOW_ROOM_INFO, "Room Info");
        }
    }

    public final void trackPackagesHotelViewBookClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_DETAILS_VIEW_ROOM, "Room Info");
    }

    public final void trackPackagesMIDCreateTripError(@NotNull String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        String str = TAG;
        String str2 = PACKAGES_MID_SERVER_ERROR;
        Log.m40552d(str, "Tracking \"" + str2 + "\" pageLoad...");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, str2, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.setProp(36, errorType);
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesMapOpenPill() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(PACKAGES_HOTEL_SEARCH_OPEN_MAP_PILL), "Search Results Map View", null, false, null, 14, null);
    }

    public final void trackPackagesMapOpenSwipe() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(PACKAGES_HOTEL_SEARCH_OPEN_MAP_SWIPE), "Search Results Map View", null, false, null, 14, null);
    }

    public final void trackPackagesMapOpenWidget() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(PACKAGES_HOTEL_SEARCH_OPEN_MAP_WIDGET), "Search Results Map View", null, false, null, 14, null);
    }

    public final void trackPackagesPOIAddedOnHISMap(int count) {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HIS_MAP_ADD_POI + count, "Infosite Map");
    }

    public final void trackPackagesPOIMarkerClick() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HIS_MAP_TAP_POI_PIN, "Infosite Map");
    }

    public final void trackPackagesPartialHotelDatesSelection(boolean isChecked) {
        String str = isChecked ? "Select" : "Deselect";
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_DESTINATION_SEARCH + ".PD." + str, "Dest Search");
    }

    public final void trackPackagesRouteHappyEmptyResults(boolean isOutboundFlight) {
        String str = (isOutboundFlight ? PACKAGES_HOTEL_RT_OUT_RESULTS : PACKAGES_HOTEL_RT_IN_RESULTS) + ".RouteHappy.Null";
        OmnitureTracking.createAndTrackLinkEvent(str, str);
    }

    public final void trackPackagesRouteHappyResultsCountRatio(boolean isOutboundFlight, int routeHappyCount, int totalCount) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(isOutboundFlight ? PACKAGES_HOTEL_RT_OUT_RESULTS : PACKAGES_HOTEL_RT_IN_RESULTS);
        sb4.append(".RouteHappy.");
        sb4.append(routeHappyCount);
        sb4.append("|");
        sb4.append(totalCount);
        OmnitureTracking.createAndTrackLinkEvent(sb4.toString(), sb4.toString());
    }

    public final void trackPackagesSavingsOnRD() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_OVERVIEW_SAVINGS_SHOWN, "Rate Details");
    }

    public final void trackPackagesSavingsPercentageOnRD(@NotNull String grade) {
        Intrinsics.checkNotNullParameter(grade, "grade");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_OVERVIEW_SAVINGS_PERCENTAGE_TEMPLATE + grade, "Rate Details");
    }

    public final void trackPackagesScrollDepth(@NotNull String scrollDepth) {
        Intrinsics.checkNotNullParameter(scrollDepth, "scrollDepth");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HOTEL_SEARCH_RESULTS_SCROLL + scrollDepth, "PackagesScrollDepth");
    }

    public final void trackPackagesSearchClick(@NotNull PackageSearchParams.PackageType packageType) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL) {
            OmnitureTracking.createAndTrackLinkEvent(String.valueOf(PACKAGES_DESTINATION_SEARCH_FH_TAB_CLICK), "Search button clicked");
            return;
        }
        if (packageType == PackageSearchParams.PackageType.FLIGHT_CAR) {
            OmnitureTracking.createAndTrackLinkEvent(String.valueOf(PACKAGES_DESTINATION_SEARCH_FC_TAB_CLICK), "Search button clicked");
        } else if (packageType == PackageSearchParams.PackageType.HOTEL_CAR) {
            OmnitureTracking.createAndTrackLinkEvent(String.valueOf(PACKAGES_DESTINATION_SEARCH_HC_TAB_CLICK), "Search button clicked");
        } else if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR) {
            OmnitureTracking.createAndTrackLinkEvent(String.valueOf(PACKAGES_DESTINATION_SEARCH_FHC_TAB_CLICK), "Search button clicked");
        }
    }

    public final void trackPackagesSearchLandMarkClickedOnHIS() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HIS_SEARCH_LOCATION_INFOSITE, "Infosite Map");
    }

    public final void trackPackagesSearchLandMarkClickedOnHISMap() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_HIS_SEARCH_LOCATION_INFOSITE_MAP, "Infosite Map");
    }

    public final void trackPackagesSearchTravelerPickerChooser(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_SEARCH_TRAVELER_PICKER_CLICK_TEMPLATE + text, "Dest Search");
    }

    public final void trackPackagesSearchValidationError(@NotNull String errorTag) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, PACKAGES_SEARCH_VALIDATION_ERROR, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.setProp(36, errorTag);
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesShoppingError(@NotNull String errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        String str = TAG;
        String str2 = PACKAGES_SHOPPING_ERROR;
        Log.m40552d(str, "Tracking \"" + str2 + "\" pageLoad...");
        AppAnalytics appAnalyticsTrackPackagesCommonDetails$default = trackPackagesCommonDetails$default(this, str2, null, 2, null);
        appAnalyticsTrackPackagesCommonDetails$default.setProp(36, errorInfo);
        appAnalyticsTrackPackagesCommonDetails$default.track();
    }

    public final void trackPackagesUpsellWidgetTap(boolean hasClassUpgraded) {
        if (hasClassUpgraded) {
            OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_UPSELL_TAP_TO_CHANGE, "Rate Details");
        } else {
            OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_UPSELL_TAP_TO_UPGRADE, "Rate Details");
        }
    }

    public final void trackPackagesUpsellWidgetVisibility() {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_BUNDLE_UPSELL_WIDGET_VISIBLE, "Rate Details");
    }

    public final void trackPackagesViewBundleLoad(@NotNull BundleWidgetStep step, boolean isFirstBundleLaunch) {
        Intrinsics.checkNotNullParameter(step, "step");
        String str = TAG;
        String str2 = PACKAGES_BUNDLE_VIEW_OVERVIEW_LOAD_TEMPLATE;
        Log.m40552d(str, "Tracking \"" + str2 + step.name() + "\" pageLoad");
        String strName = step.name();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str2);
        sb4.append(strName);
        trackPackagesCommonDetails$default(this, sb4.toString(), null, 2, null).track();
    }

    public final void trackRecentSearchDisplayed(int count) {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_RS_ITEMS_TEMPLATE + count, "Package Recent Search items displayed");
    }

    public final void trackRecentSearchItemClicked(int index, int count) {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_RS_ITEM_CLICK_TEMPLATE + index + TypeaheadConstants.DOT_VALUE + count, "Package Recent Search item Clicked");
    }

    public final void trackRoomAddOrRemove(boolean isAdded) {
        OmnitureTracking.createAndTrackLinkEvent(PACKAGES_ROOM_ADD_REMOVE_TEMPLATE + (isAdded ? "Add" : "Remove"), "Dest Search");
    }

    public final void trackRouteHappyNotApplicable(boolean isOutboundFlight) {
        String str = (isOutboundFlight ? PACKAGES_HOTEL_RT_OUT_RESULTS : PACKAGES_HOTEL_RT_IN_RESULTS) + ".RouteHappy.NA";
        OmnitureTracking.createAndTrackLinkEvent(str, str);
    }
}
