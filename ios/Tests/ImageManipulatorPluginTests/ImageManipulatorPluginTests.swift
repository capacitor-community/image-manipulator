import UIKit
import XCTest
@testable import ImageManipulatorPlugin

class ImageManipulatorPluginTests: XCTestCase {
    func testLandscapeAndRotatedPortrait() throws {
        let format = UIGraphicsImageRendererFormat()
        format.scale = 1
        let image = UIGraphicsImageRenderer(size: CGSize(width: 800, height: 600), format: format).image { context in
            context.fill(CGRect(x: 0, y: 0, width: 800, height: 600))
        }
        let portrait = UIImage(cgImage: try XCTUnwrap(image.cgImage), scale: 1, orientation: .right)
        let resized = portrait.fixOrientation().resize(maxWidth: 200, maxHeight: 300)
        XCTAssertEqual(resized.size, CGSize(width: 200, height: 266))
        XCTAssertEqual(resized.imageOrientation, .up)
        XCTAssertEqual(image.resize(maxWidth: 200, maxHeight: 300).size, CGSize(width: 200, height: 150))
        XCTAssertEqual(image.resize(maxWidth: 1, maxHeight: 0).size, CGSize(width: 1, height: 1))
    }
}
