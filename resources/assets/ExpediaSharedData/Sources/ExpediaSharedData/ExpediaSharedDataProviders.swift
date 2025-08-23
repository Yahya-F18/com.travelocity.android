import Foundation

@objc public protocol ExpediaSharedDataProvider {
     @objc func loadJSON(fromFile filename: String, bundle: Bundle?) -> Data?
}

@objc public class DefaultExpediaSharedDataProvider: NSObject, ExpediaSharedDataProvider {
    @objc public func loadJSON(fromFile filename: String, bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }

    fileprivate func loadJSON(fromFile filename: String, bundle: Bundle) -> Data? {
        if let path = bundle.path(forResource: filename, ofType: "json") {
            return try? Data(contentsOf: URL(fileURLWithPath: path))
        }
        return nil
    }
}

@objc public class AirlineCheckInIntervalsDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "AirlineCheckInIntervals", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}

@objc public class AppSearchMetadataDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "AppSearchMetadata", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}

@objc public class DateTimeFormatsDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "DateTimeFormats", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}

@objc public class ExpediaPaymentPostalCodeOptionalCountriesDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "ExpediaPaymentPostalCodeOptionalCountries", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}

@objc public class ExpediaSuggestSupportedLocalesDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "ExpediaSuggestSupportedLocales", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}

@objc public class HomeAwayBrandsUnsupportedLocalesDataProvider: DefaultExpediaSharedDataProvider {
    @objc public override func loadJSON(fromFile filename: String = "HomeAwayBrandsUnsupportedLocales", bundle: Bundle? = nil) -> Data? {
        return loadJSON(fromFile: filename, bundle: bundle ?? Bundle.coreModule)
    }
}
